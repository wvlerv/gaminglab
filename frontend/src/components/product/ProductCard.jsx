import { Link } from 'react-router'
import { assetUrl } from '../../api/client.js'
import { formatPrice, oldPrice, categoryLabel } from '../../utils/format.js'
import styles from './ProductCard.module.css'
import { useCart } from '../../context/CartContext.jsx'
import { useFavourites } from '../../context/FavouritesContext.jsx'

const LOW_STOCK_LIMIT = 5 // з якої кількості показуємо "Only N left" (як у макеті каталогу)

// Картка товару — використовується на головній, у каталозі та в "Збереженому".
// Пропси: product — дані з API; onAddToCart / onToggleFavorite — дії (якщо батько не передав — беруться з Context).
export default function ProductCard({ product, onAddToCart, onToggleFavorite }) {
  const { id, name, category, description, price, discountPercent, inStock, stock, isNew, imageUrl } = product
  const lowStock = inStock && stock > 0 && stock <= LOW_STOCK_LIMIT
  const { addItem } = useCart()
  const favourites = useFavourites()
  const isFavorite = favourites.isFavourite(id)
  const handleFavorite = onToggleFavorite ?? ((item) => favourites.toggle(item).catch(() => {}))
  // Якщо батько не передав свою дію — додаємо в кошик через глобальний стан (перший доступний колір)
  const handleAdd = onAddToCart ?? (() => addItem(product, 1, product.colors?.[0] ?? null).catch(() => {}))

  return (
    // <article> — самостійний блок контенту (семантика). Посилання — лише на назві,
    // а розтягується на всю картку через CSS. Так кнопки всередині не вкладені в <a> (це було б невалідно).
    <article className={styles.card}>
      <div className={styles.media}>
        <div className={styles.glow} aria-hidden="true" />
        {imageUrl
          ? <img src={assetUrl(imageUrl)} alt={name} className={styles.image} loading="lazy" />
          : <span className={`icon ${styles.placeholder}`} aria-hidden="true">image</span>}

        {/* Плашки "знижка" і "New" можуть бути в одного товару — показуємо обидві поруч */}
        {(discountPercent > 0 || isNew) && (
          <div className={styles.badges}>
            {discountPercent > 0 && <span className={`${styles.badge} ${styles.badgeDiscount}`}>-{discountPercent}%</span>}
            {isNew && <span className={styles.badge}>New</span>}
          </div>
        )}

      </div>

      <div className={styles.body}>
        <div className={styles.meta}>
          <span className={styles.category}>{categoryLabel(category)}</span>
          <span className={!inStock ? styles.outOfStock : lowStock ? styles.lowStock : styles.inStock}>
            <span className={styles.dot} aria-hidden="true" />
            {!inStock ? 'Out of stock' : lowStock ? `Only ${stock} left` : 'In stock'}
          </span>
        </div>

        <h3 className={styles.title}>
          <Link to={`/product/${id}`} className={styles.link} title={name}>{name}</Link>
        </h3>
        {/* "Серце" стоїть у коді ПІСЛЯ назви, щоб порядок Tab був логічним: товар -> зберегти -> кошик.
            Візуально воно все одно в правому верхньому куті (position: absolute). */}
        <button
          type="button"
          className={styles.favorite}
          aria-pressed={isFavorite}
          aria-label={isFavorite ? `Remove ${name} from saved` : `Save ${name}`}
          onClick={() => handleFavorite(product)}
        >
          <span className={`icon ${isFavorite ? styles.filled : ''}`} aria-hidden="true">favorite</span>
        </button>
        <p className={styles.description}>{description}</p>

        <div className={styles.footer}>
          {/* Зі знижкою: зверху закреслена стара ціна, під нею нова. <del> + прихований текст, бо екранні читачі не озвучують закреслення */}
          <div className={styles.priceBlock}>
            {discountPercent > 0 && (
              <del className={styles.oldPrice}><span className="visually-hidden">Was </span>{formatPrice(oldPrice(price, discountPercent))}</del>
            )}
            <span className={styles.price}>
              {discountPercent > 0 && <span className="visually-hidden">Now </span>}
              {formatPrice(price)}
            </span>
          </div>
          <button
            type="button"
            className={styles.cartButton}
            disabled={!inStock}
            aria-label={`Add ${name} to cart`}
            onClick={() => handleAdd(product)}
          >
            <span className="icon" aria-hidden="true">shopping_cart</span>
          </button>
        </div>
      </div>
    </article>
  )
}
