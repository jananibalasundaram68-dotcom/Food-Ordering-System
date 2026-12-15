const BASE = 'http://localhost:8080/api';
export function getToken(){return localStorage.getItem('foodie_token');}
export async function api(path, options={}) {
  const headers = {'Content-Type':'application/json', ...(options.headers||{})};
  if(getToken()) headers.Authorization = `Bearer ${getToken()}`;
  const res = await fetch(`${BASE}${path}`, {...options, headers});
  if(res.status===204) return null;
  const data = await res.json().catch(()=>({}));
  if(!res.ok) throw new Error(data.message || `Request failed (${res.status})`);
  return data;
}
