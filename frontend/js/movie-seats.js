// Frontend-only movie seat demo. Existing eventId bookings continue to use the live backend.
(()=>{
 const slug=new URLSearchParams(location.search).get("movie");if(!slug)return;
 const movies={
 "avengers-doomsday":["Avengers: Doomsday","Marvel · Action · 2026"],
 "avengers-endgame":["Avengers: Endgame","Marvel · Action · 2019"],
 "avengers-infinity-war":["Avengers: Infinity War","Marvel · Sci-Fi · 2018"],
 "spider-man-no-way-home":["Spider-Man: No Way Home","Marvel · Action · 2021"],
 "black-panther":["Black Panther","Marvel · Action · 2018"],
 "doctor-strange-multiverse":["Doctor Strange in the Multiverse of Madness","Marvel · Sci-Fi · 2022"],
 "guardians-vol-3":["Guardians of the Galaxy Vol. 3","Marvel · Sci-Fi · 2023"],
 "thor-love-and-thunder":["Thor: Love and Thunder","Marvel · Action · 2022"]
 };
 const movie=movies[slug];if(!movie){document.querySelector("#eventTitle").textContent="Movie not found";return}
 document.querySelector("#eventTitle").textContent=movie[0];document.querySelector("#eventCategory").textContent="MOVIE";document.querySelector("#eventMeta").textContent=movie[1]+" · 7:30 PM · Cinema 3";
 document.querySelector("#seatCount").textContent="40 seats";const grid=document.querySelector("#seatGrid");const selected=new Map();
 const price={VIP:500,PREMIUM:350,REGULAR:200};const rows=["A","B","C","D","E"];const seats=[];
 rows.forEach((row,r)=>{for(let n=1;n<=8;n++){const category=r<1?"VIP":r<3?"PREMIUM":"REGULAR";seats.push({id:row+n,row,n,category,booked:(row==="C"&&[3,4,5].includes(n))||(row==="D"&&n===7)})}});
 function render(){grid.innerHTML=rows.map(row=>`<div class="row-label">${row}</div>`+seats.filter(s=>s.row===row).map(s=>`<button type="button" class="seat ${s.booked?"booked":selected.has(s.id)?"selected":"available"} ${s.category.toLowerCase()}" data-seat="${s.id}" ${s.booked?"disabled":""} title="${s.id} · ${s.category}">${s.n}</button>`).join("")).join("");
 grid.querySelectorAll("[data-seat]").forEach(b=>b.addEventListener("click",()=>{const id=b.dataset.seat;if(selected.has(id))selected.delete(id);else selected.set(id,seats.find(s=>s.id===id));render()}));
 const chosen=[...selected.values()];document.querySelector("#selected").textContent=chosen.map(s=>s.id).join(", ")||"None";document.querySelector("#selectedCount").textContent=`${chosen.length} seat${chosen.length===1?"":"s"} selected`;const total=chosen.reduce((a,s)=>a+price[s.category],0);document.querySelector("#total").textContent="₹"+total.toLocaleString("en-IN");document.querySelector("#lockButton").disabled=!chosen.length;document.querySelector("#seatMessage").textContent=chosen.length?"Your seats are selected. Continue to payment.":"Select one or more available seats."}
 document.querySelector("#lockButton").addEventListener("click",()=>{const chosen=[...selected.values()];if(!chosen.length)return;sessionStorage.setItem("seatlock_demo_booking",JSON.stringify({movie:movie[0],slug,seats:chosen.map(s=>s.id),total:chosen.reduce((a,s)=>a+price[s.category],0),createdAt:Date.now()}));location.href="checkout.html?demo=1"});render();
})();
