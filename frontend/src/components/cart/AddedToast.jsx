import { useCart } from '../../context/CartContext.jsx'
import useAutoDismiss from '../../hooks/useAutoDismiss.js'
import styles from './AddedToast.module.css'

// Коротке повідомлення "Added to cart" після кліку на кошик у картці товару (макет "Overlay / Added to cart").
// role="status" — скрінрідер озвучить повідомлення, не перериваючи користувача.
export default function AddedToast() {
  const { lastAdded, clearLastAdded, openCart, isOpen } = useCart()

  // Ховаємо через 6 секунд, але не поки на повідомленні курсор чи фокус (WCAG 2.2.1 "Timing Adjustable")
  const pauseHandlers = useAutoDismiss(lastAdded, clearLastAdded)

  const visible = lastAdded && !isOpen
  return (
    <div role="status" className={styles.region}>
      {visible && (
        <div className={styles.toast} {...pauseHandlers}>
          <span className={`icon ${styles.ok}`} aria-hidden="true">check_circle</span>
          <p><strong>{lastAdded.product.name}</strong> added to cart</p>
          <button type="button" className={styles.view} onClick={() => { clearLastAdded(); openCart() }}>View cart</button>
        </div>
      )}
    </div>
  )
}
