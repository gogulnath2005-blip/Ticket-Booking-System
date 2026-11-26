# SeatLock – Smart Ticket Reservation Platform

A Java 17 + Spring Boot + MySQL ticket booking project focused on transactional seat reservation and concurrent access.

## Requirements
- Java 17+
- Maven 3.8+
- MySQL 8+
- VS Code Live Server (frontend)

## Database
Create the database or let the JDBC URL create it:
```sql
CREATE DATABASE seatlock_db;
```
Run the backend once to create tables through JPA, then run `database/seatlock_db.sql` to add sample events.

## Configure and run backend
Set environment variables if needed:
- `DB_URL=jdbc:mysql://localhost:3306/seatlock_db`
- `DB_USERNAME=root`
- `DB_PASSWORD=your_mysql_password`

```bash
cd backend
mvn spring-boot:run
```
API base URL: `http://localhost:8080/api`

## Run frontend
Open `frontend/` in VS Code and start Live Server from `index.html` (default port 5500).

## Demo flow
1. Register two users in separate browsers.
2. Browse events and open seat selection with an event ID.
3. Select an available seat and lock it.
4. Try the same seat from the second user; the API returns HTTP 409 while the first lock is active.
5. Confirm from checkout. Locks expire after five minutes and the scheduler removes expired rows.

## Important architecture notes
- `SeatLockService` obtains a pessimistic write lock on the seat row before checking active locks.
- `booking_seats` has a unique `(event_id, seat_id)` constraint as a final duplicate-booking guard.
- BCrypt hashes passwords.
- The payment step is intentionally simulated; never enter real card details.

## API quick reference
- `POST /api/auth/register`, `POST /api/auth/login`
- `GET /api/events`, `GET /api/events/{id}`
- `GET /api/events/{eventId}/seats`
- `POST /api/seats/lock` body: `{"eventId":1,"userId":1,"seatIds":[1]}`
- `DELETE /api/seats/lock/{token}?userId=1`
- `POST /api/bookings/confirm` body: `{"token":"...","userId":1,"paymentMethod":"UPI"}`
- `GET /api/bookings/user/{userId}`
- `GET /api/admin/dashboard`

## Current academic-project limitations
This starter implements a single-seat lock token and confirms one seat per token; frontend can select multiple seats, but production-grade multi-seat atomic booking should use one lock-session entity containing all seats and confirm the whole session in one transaction. The demo auth endpoints return user IDs but do not issue JWTs; admin routes are not yet secured with role authorization. Add JWT authentication, role checks, multi-seat lock sessions and integration tests before deploying publicly.
