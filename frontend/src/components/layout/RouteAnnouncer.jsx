import { useEffect, useRef, useState } from 'react'
import { useLocation } from 'react-router'

// У SPA сторінка не перезавантажується, тому скрінрідер сам не дізнається, що користувач "перейшов" на іншу сторінку.
// Цей компонент після зміни адреси озвучує нову назву сторінки (вона береться з <title>, який виставляє useDocumentTitle).
// Нічого не показує на екрані: це прихований aria-live регіон.
export default function RouteAnnouncer() {
  const { pathname } = useLocation()
  const [message, setMessage] = useState('')
  const isFirstRender = useRef(true)

  useEffect(() => {
    // Перше завантаження сайту браузер/скрінрідер озвучують самі — пропускаємо
    if (isFirstRender.current) {
      isFirstRender.current = false
      return undefined
    }
    const titleElement = document.querySelector('title')
    if (!titleElement) return undefined

    // Назва сторінки з'являється трохи пізніше за зміну адреси (сторінка вантажиться окремим файлом),
    // тому стежимо за змінами <title> і озвучуємо нову назву.
    const announce = () => setMessage(document.title)
    const observer = new MutationObserver(announce)
    observer.observe(titleElement, { childList: true, characterData: true, subtree: true })
    const stopWatching = setTimeout(() => observer.disconnect(), 10000)
    return () => {
      observer.disconnect()
      clearTimeout(stopWatching)
    }
  }, [pathname])

  return <div className="visually-hidden" role="status" aria-live="polite" aria-atomic="true">{message}</div>
}
