import { useEffect, useState } from 'react'

// Автоматично ховає повідомлення через delay мс, але ПОКИ на ньому курсор або фокус — таймер стоїть
// (WCAG 2.2.1 "Timing Adjustable": користувач має встигнути прочитати повідомлення й натиснути кнопку).
//   key — саме повідомлення (null, коли його немає); onDismiss — що зробити, коли час вийшов.
// Повертає обробники подій — їх треба розгорнути на елементі повідомлення: <div {...pauseHandlers}>.
// Пауза прив'язана до конкретного повідомлення (pausedKey === key), тож нове повідомлення
// не успадковує "паузу" попереднього, навіть якщо те зникло з-під курсора.
export default function useAutoDismiss(key, onDismiss, delay = 6000) {
  const [pausedKey, setPausedKey] = useState(null)
  const paused = key != null && pausedKey === key

  useEffect(() => {
    if (key == null || paused) return
    const timer = setTimeout(onDismiss, delay)
    return () => clearTimeout(timer)
  }, [key, paused, onDismiss, delay])

  const pause = () => setPausedKey(key)
  const resume = () => setPausedKey(null)
  return { onMouseEnter: pause, onMouseLeave: resume, onFocus: pause, onBlur: resume }
}
