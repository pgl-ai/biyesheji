export const courseList = async () => {
  return await fetch('/api/course/list').then(res => res.json())
}