// 6599 -> "6 599 UAH" (як у макеті)
export function formatPrice(value) {
  const number = Number(value)
  return `${Math.round(number).toString().replace(/\B(?=(\d{3})+(?!\d))/g, ' ')} UAH`
}

// Категорія з бекенду (вона завжди в однині: "Headset", "Controller") -> підпис на картці (як у макеті: "GAMING MOUSE")
const CATEGORY_LABELS = {
  Mouse: 'Gaming mouse',
  Headset: 'Gaming headset',
  Keyboard: 'Gaming keyboard',
  Controller: 'Controller',
}
export function categoryLabel(category) {
  return CATEGORY_LABELS[category] ?? category
}

// Категорія -> назва в множині для фільтрів, "таблеток" і "хлібних крихт" (як у макеті: "Mice", "Controllers")
const CATEGORY_PLURALS = {
  Desktop: 'Desktops', Laptop: 'Laptops', Monitor: 'Monitors', Keyboard: 'Keyboards', Mouse: 'Mice', Mat: 'Mats',
  Controller: 'Controllers', Headset: 'Headsets', Microphone: 'Microphones', Webcam: 'Webcams',
  Console: 'Consoles', Chair: 'Chairs', Desk: 'Desks',
}
export function categoryPlural(category) {
  return CATEGORY_PLURALS[category] ?? category
}
