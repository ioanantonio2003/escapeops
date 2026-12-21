# EscapeOps — Business Requirements & MVP Specification

## 1. Domain Description

**EscapeOps** is a backend REST API for managing the day-to-day operations and live gameplay sessions of an escape room venue. It centralizes the venue's catalog of themed escape rooms and their narrative storylines, tracks game masters who supervise runs, maintains a registry of players, enforces booking and capacity rules for scheduled team sessions, and records hints delivered to teams during live gameplay.

---

## 2. Business Requirements (`BR1`–`BR10`)

- **BR1 — Escape Room & Storyline Creation:** Venue operators must be able to register a new escape room with a name, theme, difficulty level (`EASY`, `MEDIUM`, `HARD`), maximum player capacity, game duration in minutes, active status, and its dedicated storyline (synopsis, lore author, and age rating).
- **BR2 — Escape Room Catalog & Filtering:** Staff must be able to list all escape rooms, filter rooms by difficulty level, and retrieve detailed information for a specific escape room by its identifier.
- **BR3 — Game Master Registration & Email Uniqueness:** The system must allow onboarding game masters with a full name, specialization, and email address, rejecting registrations that reuse an existing email address.
- **BR4 — Game Master Directory:** Venue operators must be able to list all registered game masters so they can assign staff to upcoming booking sessions.
- **BR5 — Player Registration & Email Uniqueness:** The system must allow registering players with a username, phone number, and email address, ensuring that each player email address is unique across the registry.
- **BR6 — Player Directory:** Staff must be able to list all registered players in order to associate participants with team bookings.
- **BR7 — Session Booking & Referential Validation:** Operators must be able to book a team session with a team name and scheduled future date/time, linking an existing escape room, an existing game master, and existing registered players.
- **BR8 — Room Capacity Enforcement:** When creating a booking session, the system must validate that the number of participating players does not exceed the selected escape room's `maxPlayers` capacity.
- **BR9 — Session Overview & Status Transitions:** Operators and game masters must be able to list all booking sessions and update a session's lifecycle status (`SCHEDULED`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`).
- **BR10 — Live Hint Logging & History:** Game masters must be able to record hints delivered during an existing booking session (clue text and delivery minute) and retrieve the list of all hints logged for a given session.

---

## 3. Main MVP Features

The MVP is structured around **5 core features** derived directly from `BR1`–`BR10`:

1. **Escape Room & Storyline Management** (`BR1`, `BR2`)
   - Manage the venue's escape rooms together with their attached narrative storylines.
   - Supports creating rooms with storylines, listing all rooms with optional difficulty filtering, and fetching a single room by ID (`/api/rooms`).

2. **Game Master Management** (`BR3`, `BR4`)
   - Manage the staff members who run and supervise escape room sessions.
   - Supports registering game masters with unique email validation and listing all game masters (`/api/game-masters`).

3. **Player Registry** (`BR5`, `BR6`)
   - Maintain a centralized registry of customers who participate in escape room teams.
   - Supports registering players with unique email validation and listing all players (`/api/players`).

4. **Session Booking** (`BR7`, `BR8`, `BR9`)
   - Coordinate scheduled escape room runs for teams by tying together a room, a game master, and participating players.
   - Supports transactional booking creation (validating referenced entities and room capacity), listing all sessions, and updating session status (`/api/sessions`).

5. **Live Hint Tracking** (`BR10`)
   - Track clues provided by game masters to teams during live gameplay for operational visibility and post-game review.
   - Supports logging a new hint for an existing booking session and listing all hints recorded for that session (`/api/sessions/{sessionId}/hints`).

---

## 4. Domain Entities & Relationships

The domain model consists of **6 entities**:

| Entity | Table | Key Attributes |
| --- | --- | --- |
| `EscapeRoom` | `escape_rooms` | `id`, `name`, `theme`, `difficulty` (`EASY`/`MEDIUM`/`HARD`), `maxPlayers`, `durationMinutes`, `active` |
| `RoomStoryline` | `room_storylines` | `id`, `synopsis`, `loreAuthor`, `ageRating` |
| `GameMaster` | `game_masters` | `id`, `fullName`, `email` (unique), `specialization` |
| `BookingSession` | `booking_sessions` | `id`, `teamName`, `scheduledAt`, `status` (`SCHEDULED`/`IN_PROGRESS`/`COMPLETED`/`CANCELLED`) |
| `Player` | `players` | `id`, `username`, `email` (unique), `phone` |
| `HintLog` | `hint_logs` | `id`, `clueText`, `deliveredAtMinute` |

### Relationships

- **`EscapeRoom` 1 : 1 `RoomStoryline`** — Each escape room has exactly one associated storyline (managed via cascading persistence from `EscapeRoom`).
- **`EscapeRoom` 1 : N `BookingSession`** — One escape room can host many booking sessions; each booking session takes place in one escape room.
- **`GameMaster` 1 : N `BookingSession`** — One game master can supervise many booking sessions; each booking session is assigned to one game master.
- **`BookingSession` N : M `Player`** — A booking session includes multiple players, and a player can participate in multiple sessions over time (mapped via the `session_players` join table).
- **`BookingSession` 1 : N `HintLog`** — One booking session can have multiple hint logs recorded during gameplay; each hint log belongs to one booking session.
