export const userList = async () => {
  return await fetch('/api/user/list').then(res => res.json())
}
export const userAdd = async (data) => {
  return await fetch('/api/user/add', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data)
  })
}
export const userUpdate = async (data) => {
  return await fetch('/api/user/update', {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data)
  })
}
export const userDelete = async (id) => {
  return await fetch(`/api/user/delete/${id}`, { method: 'DELETE' })
}