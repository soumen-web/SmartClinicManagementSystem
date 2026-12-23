function setupLogin(role){
 const form=document.getElementById('loginForm');
 form.addEventListener('submit',async e=>{
  e.preventDefault();const data=Object.fromEntries(new FormData(form).entries());
  const msg=document.getElementById('message');msg.className='notice';msg.textContent='Signing in…';
  try{
   const res=await fetch('http://localhost:8080/api/auth/login',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({...data,role:role.toUpperCase()})});
   const body=await res.json();if(!res.ok)throw new Error(body.message||'Login failed');
   localStorage.setItem('clinicToken',body.data.token);localStorage.setItem('clinicRole',body.data.role);localStorage.setItem('clinicEmail',body.data.email);
   location.href='dashboard.html';
  }catch(err){msg.className='notice error';msg.textContent=err.message+' — ensure backend and database are running.';}
 });
}
