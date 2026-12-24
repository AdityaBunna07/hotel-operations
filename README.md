# Hotel Room Reservation and Housekeeping System

Spring Boot + MySQL API with an Angular dashboard. It manages the five required entities: RoomType, Room, Guest, Reservation, and HousekeepingTask.

## Requirements

Install JDK 21, Maven 3.9+, MySQL 8+, Node.js 20+, and Angular CLI. This computer does not currently have a Java runtime, so the backend could not be compiled here.

## Run

1. Create the database by running `database/schema.sql` in MySQL Workbench (or let Hibernate create it).
2. Set `DB_USERNAME` and `DB_PASSWORD` environment variables if your MySQL credentials are not `root` / blank.
3. Run `mvn spring-boot:run` from `backend`.
4. Run `npm install` then `npm start` from `frontend`.

The API runs on `http://localhost:8080`; the UI runs on `http://localhost:4200`.

## API summary

All five resources support collection GET, GET by ID, POST, PUT and DELETE: `/api/room-types`, `/api/rooms`, `/api/guests`, `/api/reservations`, `/api/housekeeping-tasks`.

`GET /api/rooms/availability?from=2027-01-10&to=2027-01-12` returns active, ready rooms with no overlapping confirmed/check-in reservation. `PATCH /api/reservations/{id}/status?value=CHECKED_OUT` creates a cleaning task and marks its room `CLEANING`; completing a task marks the room `READY`.

## Business rules

- Check-out must be after check-in; guest count cannot exceed room capacity.
- Confirmed and checked-in reservations cannot overlap for a room.
- The room readiness lifecycle is Ready → Occupied → Cleaning → Ready.

## GitHub

The repository is initialized locally. Create an empty GitHub repository, then run:

```powershell
git add .
git commit -m "Initial hotel operations system"
git remote add origin https://github.com/YOUR-USERNAME/hotel-operations.git
git push -u origin main
```
