async function authSubmit(mode){
 const name=document.querySelector('#name')?.value;
 const email=document.querySelector('#email').value;
 const password=document.querySelector('#password').value;
 try{const user=await api('/auth/'+mode,{method:'POST',body:JSON.stringify(mode==='register'?{fullName:name,email,password}:{email,password})});
 localStorage.setItem('seatlock_user',JSON.stringify(user));location.href='events.html';}
 catch(e){toast(e.message)}
}
