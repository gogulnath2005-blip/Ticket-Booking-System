async function loadAdmin(){const root=document.querySelector('#adminStats');if(!root)return;try{const d=await api('/admin/dashboard');root.innerHTML=`<div class="card"><h3>${d.events}</h3><p>Events</p></div><div class="card"><h3>${d.bookings}</h3><p>Bookings</p></div><div class="card"><h3>₹${d.revenue}</h3><p>Revenue</p></div>`}catch(e){toast(e.message)}}
loadAdmin();
