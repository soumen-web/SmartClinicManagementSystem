async function loadDashboard(role){
 if(!localStorage.getItem('clinicToken')){location.href='login.html';return;}
 const content=document.getElementById('content');
 try{
  if(role==='patient'){
   const doctors=await api('/doctors');content.innerHTML='<h3>Find a doctor</h3><div class="row"><input id="doctorSearch" placeholder="Search specialty"><button id="searchBtn">Search</button></div><div id="doctorList"></div><h3>My appointments</h3><div id="appointments"></div>';
   const render=(items)=>{document.getElementById('doctorList').innerHTML=items.map(d=>`<div class="doctor"><b>${d.fullName}</b><br><small>${d.specialty}</small></div>`).join('')||'No doctors found';};
   render(doctors.data);document.getElementById('searchBtn').onclick=()=>render(doctors.data.filter(d=>d.specialty.toLowerCase().includes(document.getElementById('doctorSearch').value.toLowerCase())||d.fullName.toLowerCase().includes(document.getElementById('doctorSearch').value.toLowerCase())));
   const ap=await api('/appointments/patient');document.getElementById('appointments').innerHTML=ap.data.map(a=>`<div class="doctor">${a.appointmentTime} · ${a.status}</div>`).join('')||'No appointments yet';
  }else if(role==='doctor'){
   content.innerHTML='<h3>Appointments</h3><label>Appointment date</label><input type="date" id="dateFilter"><div id="appointmentList" class="notice">Choose a date to load appointments.</div>';
   document.getElementById('dateFilter').onchange=async e=>{try{const res=await api('/appointments/doctor/1?date='+e.target.value);document.getElementById('appointmentList').innerHTML=JSON.stringify(res.data,null,2);}catch(err){document.getElementById('appointmentList').textContent=err.message;}};
  }else{
   content.innerHTML='<h3>Add a doctor</h3><p class="muted">Doctor provisioning is exposed as an admin-only API extension point. The demo endpoint returns a clear configuration response until account provisioning is enabled.</p><p>Use the API documentation to test doctor directory and reporting endpoints.</p>';
  }
 }catch(err){content.innerHTML='<div class="notice error">'+err.message+'</div>';}
}
