# GamingLab — frontend

Online store UI for the GamingLab project (course work «Основи дизайну UI/UX», lab 3).
React single-page application that talks to the Spring Boot backend in `../backend`.

## Stack

- React 19, React Router 7 (pages are lazy-loaded)
- Vite 8
- CSS Modules + design tokens (`src/styles/tokens.css`) taken from the Figma UI kit
- State: React Context (cart, auth, favourites) + local `useState`; catalog filters live in the URL

## Run locally

Start the backend first (see `../backend/README.md`, it listens on `http://localhost:8080`), then:

```bash
cd frontend
npm install
npm run dev      # http://localhost:5173
```

In development Vite proxies `/api` and `/images/products` to `http://localhost:8080`
(`vite.config.js`), so no CORS setup is needed locally.

## Scripts

| Command           | What it does                              |
| ----------------- | ----------------------------------------- |
| `npm run dev`     | Dev server with hot reload                |
| `npm run build`   | Production build into `dist/`             |
| `npm run preview` | Serves the production build locally       |
| `npm run lint`    | ESLint (run it before every commit)       |

## Deploy

1. Set the backend address at build time:
   `VITE_API_URL=https://<your-backend-host> npm run build`
   (without it the app calls its own origin).
2. Publish the `dist/` folder as a static site.
3. Configure a **SPA fallback** — every unknown path must return `index.html`,
   otherwise reloading `/catalog` or `/product/5` gives a 404:
   - Netlify / Cloudflare Pages: `public/_redirects` is already included and is copied into `dist/`.
   - Render (Static Site): add a rewrite rule `/*` → `/index.html` in *Redirects/Rewrites*.
   - Vercel: add a `vercel.json` rewrite from `/(.*)` to `/index.html`.
4. Add the deployed frontend address to the backend CORS settings
   (`backend/.../config/CorsConfig.java`), otherwise the browser blocks API requests.

## Structure

```
src/
  api/          requests to the backend (client.js holds fetch wrapper, token, ApiError)
  context/      CartContext, AuthContext, FavouritesContext
  hooks/        useApi (loading / data / error), useDocumentTitle
  components/   ui, form, layout, catalog, product, cart, auth, account, home
  pages/        one file per screen (+ pages/account for the personal area)
  styles/       design tokens
  utils/        formatting, validation, order helpers
  data/         static data (menu, delivery options, info pages)
```

## Routes

| Path                         | Page                                  |
| ---------------------------- | ------------------------------------- |
| `/`                          | Home                                  |
| `/catalog`, `/catalog/:section` | Catalog (`pc`, `console`, `accessories`) |
| `/product/:id`               | Product page                          |
| `/saved`                     | Saved gear (favourites)               |
| `/login`, `/signup`          | Authentication                        |
| `/account`, `/account/orders`, `/account/orders/:orderNumber` | Personal area (login required) |
| `/checkout`, `/checkout/success` | Checkout (own minimal header)     |
| `/info/:slug`                | Information pages                     |
| `*`                          | 404                                   |

## Accessibility

- Semantic landmarks (`header`, `nav`, `main`, `footer`), «Skip to content» link, visible `:focus-visible` outline.
- Every field has a `<label>`; validation errors are linked with `aria-describedby`.
- Dialogs use the native `<dialog>` element (focus trap and Esc out of the box).
- Each page sets its own `<title>` (`useDocumentTitle`) and a hidden live region announces the new page after navigation (`RouteAnnouncer`).
