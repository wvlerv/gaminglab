import { useEffect } from 'react'

const SITE_NAME = 'GamingLab'

// Заголовок вкладки браузера (<title>) для кожної сторінки: "Назва сторінки — GamingLab".
// Це вимога WCAG 2.4.2 (Page Titled): скрінрідер першим зачитує саме заголовок, а в історії
// й закладках сторінки відрізняються одна від одної.
// Порожній title (дані ще вантажаться) — нічого не міняємо, щоб не миготіла "порожня" назва.
export function useDocumentTitle(title) {
  useEffect(() => {
    if (!title) return
    document.title = `${title} — ${SITE_NAME}`
  }, [title])
}
