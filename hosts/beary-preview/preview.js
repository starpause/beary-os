// Loaded only by the standalone APK. Keep the comparison study deterministic.
const hour = new Date().getHours()
dark = hour < 7 || hour >= 19
picking = !localStorage.getItem('preview-started')
render()
document.addEventListener('click', event => {
  if (event.target.closest('.picker .primary, .picker .later')) {
    localStorage.setItem('preview-started', '1')
  }
}, true)

function updateClock() {
  const clock = document.querySelector('#sample .clock')
  if (!clock) return
  const now = new Date()
  clock.firstChild.nodeValue = now.toLocaleTimeString('en-US', {
    hour: 'numeric', minute: '2-digit'
  }).replace(/\s*[AP]M$/, '')
  const date = clock.querySelector('span').firstChild
  date.nodeValue = now.toLocaleDateString('en-US', {
    weekday: 'short', month: 'short', day: 'numeric'
  })
}
new MutationObserver(updateClock).observe(document.querySelector('#board'), {childList:true, subtree:true})
updateClock()
setInterval(updateClock, 15000)

window.previewBack = () => {
  const phone = document.querySelector('#sample')
  if (picking && !onboarding) phone.querySelector('.later').click()
  else if (phone.querySelector('.panel')) phone.querySelector('.panel .row button').click()
  else return false
  return true
}
