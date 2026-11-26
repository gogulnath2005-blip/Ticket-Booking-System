const API = 'http://localhost:8080/api';
async function api(path, options={}) {
 const response=await fetch(API+path,{headers:{'Content-Type':'application/json',...(options.headers||{})},...options});
 const data=response.status===204?null:await response.json().catch(()=>({}));
 if(!response.ok) throw new Error(data.message||'Request failed'); return data;
}
function currentUser(){return JSON.parse(localStorage.getItem('seatlock_user')||'null')}
function requireUser(){const u=currentUser();if(!u){location.href='login.html';throw new Error('Please sign in')}return u}
function toast(message){let el=document.getElementById('toast');if(!el){el=document.createElement('div');el.id='toast';el.style='position:fixed;bottom:24px;right:24px;background:#242d52;padding:14px 20px;border-radius:12px;z-index:99';document.body.append(el)}el.textContent=message;el.hidden=false;setTimeout(()=>el.hidden=true,2800)}
