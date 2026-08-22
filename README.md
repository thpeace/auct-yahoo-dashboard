# auct-yahoo-dashboard

Minimal full-stack starter for a Yahoo Auction Japan bidding dashboard:

- **backend/**: Spring Boot API (`/api/dashboard?keyword=`) returning interested auction items with bid + shipping totals.
- **frontend/**: React dashboard that loads and displays item rows, total bid value, total shipping value, and grand total.

## Run backend

```bash
cd /home/runner/work/auct-yahoo-dashboard/auct-yahoo-dashboard/backend
mvn spring-boot:run
```

## Run frontend

```bash
cd /home/runner/work/auct-yahoo-dashboard/auct-yahoo-dashboard/frontend
npm install
npm run dev
```

Set `VITE_API_BASE_URL` if backend is not running on `http://localhost:8080`.
