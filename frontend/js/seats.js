let selected = new Set();
let activeLocks = [];
let seatData = [];
let refreshTimer = null;

const params = new URLSearchParams(location.search);
const eventId = params.get('eventId') || params.get('id');

async function loadEventDetails() {
  if (!eventId) {
    showSeatMessage('No event was selected. Go back to Discover and choose an event.', true);
    document.querySelector('#eventTitle').textContent = 'Event not selected';
    return;
  }
  try {
    const event = await api(`/events/${eventId}`);
    document.querySelector('#eventTitle').textContent = event.title || 'Selected event';
    document.querySelector('#eventCategory').textContent = event.category || 'LIVE EVENT';
    document.querySelector('#eventMeta').textContent =
      [event.venue, event.city, event.eventDate].filter(Boolean).join(' · ');
  } catch (error) {
    document.querySelector('#eventTitle').textContent = 'Event details unavailable';
    showSeatMessage(error.message, true);
  }
}

async function loadSeats() {
  const root = document.querySelector('#seatGrid');
  if (!root || !eventId) return;

  try {
    const freshSeats = await api(`/events/${eventId}/seats`);
    seatData = Array.isArray(freshSeats) ? freshSeats : [];
    // Remove any selection that another user has locked/booked since the last refresh.
    for (const id of [...selected]) {
      const seat = seatData.find(item => Number(item.id) === Number(id));
      if (!seat || seat.status !== 'AVAILABLE') selected.delete(id);
    }
    renderSeats();

    if (!seatData.length) {
      showSeatMessage('No seats have been created for this event yet. Stop and restart Spring Boot once so its seat initializer can create them.', true);
      document.querySelector('#seatCount').textContent = 'No seats found';
    } else {
      showSeatMessage('Select one or more available seats.');
      document.querySelector('#seatCount').textContent = `${seatData.length} seats in this layout`;
    }
  } catch (error) {
    showSeatMessage(`${error.message}. Check that Spring Boot is running on port 8080.`, true);
  }
}

function renderSeats() {
  const root = document.querySelector('#seatGrid');
  if (!root) return;
  if (!seatData.length) {
    root.innerHTML = '';
    updateSummary();
    return;
  }

  const rows = [...new Set(seatData.map(seat => seat.row))].sort();
  root.innerHTML = rows.map(row => {
    const rowSeats = seatData.filter(seat => seat.row === row)
      .sort((a, b) => Number(a.number) - Number(b.number));
    return `<div class="row-label">${escapeHtml(row)}</div>` +
      rowSeats.map(seat => {
        const id = Number(seat.id);
        const isSelected = selected.has(id);
        const status = String(seat.status || 'AVAILABLE').toUpperCase();
        const category = String(seat.category || 'REGULAR').toLowerCase();
        const disabled = status !== 'AVAILABLE' && !isSelected;
        const stateClass = isSelected ? 'selected' : status.toLowerCase();
        const label = `${seat.row}${seat.number}`;
        return `<button type="button" class="seat ${stateClass} ${category}"
          data-seat-id="${id}" aria-label="Seat ${label}, ${isSelected ? 'selected' : status.toLowerCase()}"
          title="${label} · ${escapeHtml(seat.category || 'REGULAR')} · ${status}"
          ${disabled ? 'disabled' : ''}>${escapeHtml(String(seat.number))}</button>`;
      }).join('');
  }).join('');

  root.querySelectorAll('[data-seat-id]').forEach(button => {
    button.addEventListener('click', () => {
      const id = Number(button.dataset.seatId);
      const seat = seatData.find(item => Number(item.id) === id);
      if (!seat || seat.status !== 'AVAILABLE') return;
      if (selected.has(id)) selected.delete(id);
      else selected.add(id);
      renderSeats();
    });
  });
  updateSummary();
}

function updateSummary() {
  const chosen = [...selected].map(id => seatData.find(seat => Number(seat.id) === Number(id))).filter(Boolean);
  const names = chosen.map(seat => `${seat.row}${seat.number}`);
  const total = chosen.reduce((sum, seat) => sum + priceFor(seat.category), 0);
  document.querySelector('#selected').textContent = names.join(', ') || 'None';
  document.querySelector('#selectedCount').textContent = `${chosen.length} seat${chosen.length === 1 ? '' : 's'} selected`;
  document.querySelector('#total').textContent = `₹${total.toLocaleString('en-IN')}`;
  document.querySelector('#lockButton').disabled = chosen.length === 0;
}

function priceFor(category) {
  return ({ VIP: 500, PREMIUM: 350, REGULAR: 200 })[String(category || '').toUpperCase()] || 200;
}

function showSeatMessage(message, isError = false) {
  const element = document.querySelector('#seatMessage');
  if (!element) return;
  element.textContent = message;
  element.className = `seat-message${isError ? ' error' : ''}`;
}

function escapeHtml(value) {
  return String(value).replace(/[&<>"']/g, char => ({
    '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
  })[char]);
}

async function lockSelected() {
  const user = requireUser();
  if (!selected.size) return toast('Select at least one available seat.');
  const button = document.querySelector('#lockButton');
  button.disabled = true;
  button.textContent = 'Locking seats…';

  try {
    activeLocks = await api('/seats/lock', {
      method: 'POST',
      body: JSON.stringify({
        eventId: Number(eventId),
        userId: user.id,
        seatIds: [...selected]
      })
    });
    sessionStorage.setItem('seatlock_tokens', JSON.stringify(activeLocks));
    sessionStorage.setItem('seatlock_event', eventId);
    location.href = 'checkout.html';
  } catch (error) {
    showSeatMessage(error.message || 'Could not lock the selected seats. Please try again.', true);
    selected.clear();
    await loadSeats();
  } finally {
    button.textContent = 'Lock seats for 5 minutes →';
    updateSummary();
  }
}

if (document.querySelector('#seatGrid')) {
  loadEventDetails();
  loadSeats();
  refreshTimer = setInterval(loadSeats, 10000);
  window.addEventListener('beforeunload', () => {
    if (refreshTimer) clearInterval(refreshTimer);
  });
}
