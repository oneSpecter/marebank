# MareBank — Frontend

Interfaccia web Angular per l’home banking MareBank. Offre gestione carte, movimenti, shop e un’area admin per la supervisione del sistema.

## Stack
- Angular 19, TypeScript
- PrimeNG/PrimeIcons per componenti UI
- Chart.js per grafici

## Requisiti
- Node.js 20+ e npm
- Backend MareBank attivo su `http://localhost:8080` con CORS e cookie (`withCredentials`) abilitati

## Avvio rapido
```bash
npm install          # una volta sola
npm start            # http://localhost:4200
```

Build produzione:
```bash
npm run build
```

Test unitari:
```bash
npm test
```

## Configurazione API
Gli endpoint sono puntati di default a `http://localhost:8080`. Per modificarli:
- Autenticazione: `src/app/services/auth/auth.service.ts`
- API principali carte/transazioni: `src/app/services/main/main.service.ts`
- Area admin: `src/app/services/admin-area/admin-area.service.ts`

## Funzionalità principali
- Autenticazione: login, registrazione, check sessione con cookie; guardie `AuthGuard`/`AdminGuard` proteggono le route.
- Dashboard utente (`/home`): saldo complessivo, elenco carte, accesso rapido allo shop.
- Gestione carte: creazione da tipologia disponibile, dettaglio carta con grafico entrate/uscite e ultime transazioni, eliminazione carta.
- Movimenti globali (`/movimenti`): lista movimenti ordinati e grafico a ciambella entrate vs uscite.
- Shop (`/shop`): acquisto/vendita di merchandise con addebito sulla carta selezionata.
- Area Admin: pannelli per gestione utenti, transazioni, carte, tipologie di carta e creazione/gestione admin.

## Struttura utile
- Routing: `src/app/app.routes.ts`
- Root config: `src/app/app.config.ts`
- Componenti principali in `src/app/components/*`
- Model/DTO in `src/app/models/*`
