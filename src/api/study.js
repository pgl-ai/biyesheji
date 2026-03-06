export const studyRecord = async () => {
  return await fetch('/api/study/record').then(res => res.json())
}