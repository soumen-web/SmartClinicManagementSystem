const API_BASE = localStorage.getItem('clinicApi') || 'http://localhost:8080/api';
async function api(path, options={}) {
 const token=localStorage.getItem('clinicToken');
 const headers={'Content-Type':'application/json',...(options.headers||{})};
 if(token) headers.Authorization='Bearer '+token;
 const response=await fetch(API_BASE+path,{...options,headers});
 const body=await response.json().catch(()=>({message:'Unexpected response'}));
 if(!response.ok) throw new Error(body.message||'Request failed');
 return body;
}
function logout(){localStorage.removeItem('clinicToken');localStorage.removeItem('clinicRole');location.href='../defineRole.html';}
