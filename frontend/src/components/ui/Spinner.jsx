import styles from './Spinner.module.css'

// Індикатор завантаження (замість голого тексту "Loading…").
// Обертове коло — лише для очей (aria-hidden); скрінрідер чує підпис із role="status".
//   label — що саме вантажиться ("Loading products").
export default function Spinner({ label = 'Loading' }) {
  return (
    <div className={styles.wrap} role="status">
      <span className={styles.spinner} aria-hidden="true" />
      <span className="visually-hidden">{label}…</span>
    </div>
  )
}
