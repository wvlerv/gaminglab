const COLOR_NAMES = {
  '#000000': 'Black',
  '#111111': 'Black',
  '#FFFFFF': 'White',
  '#C8FF24': 'Neon green',
  '#5F6FD6': 'Cobalt blue',
  '#E91E63': 'Magenta',
  '#E2AFC7': 'Pink',
  '#A0A0A0': 'Gray',
  '#9DA6FF': 'Silver',
  '#3A3A3A': 'Graphite',
  '#404040': 'Graphite',
}
export function colorName(hex) {
  // Якщо на бекенді з'явиться новий колір без назви — показуємо нейтральне "Custom", а не HEX-код
  return COLOR_NAMES[hex?.toUpperCase()] ?? 'Custom'
}
