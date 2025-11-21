# Eclipse Hotel - Backend (Spring Boot)

Projeto gerado para o desafio técnico. Contém APIs para `customers`, `rooms` e `reservations`.

Endpoints principais:
- GET /api/customers
- POST /api/customers
- GET /api/rooms
- POST /api/rooms
- POST /api/reservations -> abrir
- POST /api/reservations/{id}/close?status=FINISHED -> encerrar
- GET /api/reservations/search?start=2025-01-01&end=2025-01-31
- GET /api/reservations/occupied

H2 console: /h2-console

Cache: Caffeine com TTL 30 segundos
