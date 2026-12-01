// Мегаменю з макету (Homepage PC / Console / Accessories Megamenu).
// Посилання ведуть у каталог з відповідними фільтрами там, де такі товари є на бекенді;
// для підкатегорій, яких у базі поки немає, — на сторінку розділу.
// promo.image — фото для фону промо-картки, лежать у frontend/public/images/menu/ (не з бекенду).
const q = (params) => `/catalog?${new URLSearchParams(params)}`

export const MENU = [
  {
    id: 'pc',
    label: 'PC',
    to: '/catalog/pc',
    columns: [
      { title: 'Explore PC', links: [
        ['Desktops & Components', '/catalog/pc?category=Desktop'], ['Laptops & Accessories', '/catalog/pc?category=Laptop'], ['Monitors', '/catalog/pc?category=Monitor'],
        ['Storage & Drives', '/catalog/pc?category=Storage'], ['PC Build Kits', '/catalog/pc'],
      ] },
      { title: 'Peripherals', links: [
        ['Mechanical Keyboards', '/catalog/pc?category=Keyboard'], ['Gaming Mice', '/catalog/pc?category=Mouse'],
        ['Mouse Mats', '/catalog/pc?category=Mat'], ['Controllers for PC', '/catalog/pc?category=Controller'],
      ] },
      { title: 'Streaming & Audio', links: [
        ['Headsets', '/catalog/pc?category=Headset'], ['Microphones', '/catalog/pc?category=Microphone'], ['Webcams', '/catalog/pc?category=Webcam'], ['Capture Cards', '/catalog/pc'],
      ] },
    ],
    promo: { badge: 'New release', title: 'Viper V3 Pro', text: 'Mice, keyboards, headsets & more for peak performance.', image: '/images/menu/promo-pc.webp', to: '/catalog/pc?category=Mouse' },
  },
  {
    id: 'console',
    label: 'Console',
    to: '/catalog/console',
    columns: [
      { title: 'PlayStation', links: [
        ['PS5 Consoles', q({ platform: 'PlayStation 5', category: 'Console' })], ['DualSense Controllers', q({ platform: 'PlayStation 5', category: 'Controller' })],
        ['PS5 Headsets', q({ platform: 'PlayStation 5', category: 'Headset' })], ['Storage Expansion', q({ platform: 'PlayStation 5' })],
      ] },
      { title: 'Xbox', links: [
        ['Xbox Series X|S', q({ platform: 'Xbox Series X/S' })], ['Wireless Controllers', q({ platform: 'Xbox Series X/S', category: 'Controller' })],
        ['Xbox Headsets', q({ platform: 'Xbox Series X/S', category: 'Headset' })], ['Storage Cards', q({ platform: 'Xbox Series X/S' })],
      ] },
      { title: 'Nintendo', links: [
        ['Switch Consoles', q({ platform: 'Nintendo Switch' })], ['Joy-Con & Pro Controllers', q({ platform: 'Nintendo Switch', category: 'Controller' })],
        ['Cases & Protection', q({ platform: 'Nintendo Switch' })], ['MicroSD Cards', q({ platform: 'Nintendo Switch' })],
      ] },
    ],
    promo: { badge: '-15%', title: 'DualSense Edge', text: 'Pro-level control and customization for competitive play.', image: '/images/menu/promo-console.webp', to: q({ platform: 'PlayStation 5', category: 'Controller' }), tone: 'discount' },
  },
  {
    id: 'accessories',
    label: 'Accessories',
    to: '/catalog/accessories',
    columns: [
      { title: 'Furniture', links: [['Gaming Chairs', '/catalog?category=Chair'], ['Ergonomic Desks', '/catalog?category=Desk'], ['Monitor Arms', '/catalog/accessories'], ['Floor Mats', '/catalog/accessories']] },
      { title: 'Room Setup', links: [['Smart RGB Lighting', '/catalog/accessories'], ['Acoustic Panels', '/catalog/accessories'], ['Cable Management', '/catalog/accessories'], ['Headphone Stands', '/catalog/accessories']] },
      { title: 'Gear Care & Merch', links: [['Cleaning Kits', '/catalog/accessories'], ['Keycap Sets', '/catalog/accessories'], ['Apparel', '/catalog/accessories'], ['Backpacks & Bags', '/catalog/accessories']] },
    ],
    promo: { badge: 'Bestseller', title: 'Razer Gigantus V2 XXL', text: 'Extra-large mouse mat for\nfull-desk setups.', image: '/images/menu/promo-accessories.webp', to: '/catalog/accessories' },
  },
]
