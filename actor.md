# Actors and Boundary — Campus Library System

## Candidates

| Noun from R1–R10                   | Actor / inside / not an actor | Reason                                                                          |
| ---------------------------------- | ----------------------------- | ------------------------------------------------------------------------------- |
| Student                            | actor                         | External person borrowing and using library services (generalized as Member)    |
| Staff                              | actor                         | External person using library services (generalized as Member)                  |
| Librarian                          | actor                         | External staff role maintaining catalogue, extending loans, waiving fines       |
| Visitor (anonymous)                | actor                         | External unauthenticated person searching the catalogue (R9)                    |
| University IdP                     | actor                         | External OIDC identity provider authenticating cards (R10)                      |
| CampusPay                          | actor                         | External payment provider collecting fines (R5)                                 |
| Mail relay                         | actor                         | External SMTP service delivering notification e-mails (R8)                      |
| Time                               | actor (`<<time>>`)            | External clock trigger initiating daily due-date reminders (R8)                 |
| Book / Copy                        | inside                        | Domain data managed by the system                                               |
| Loan / Reservation / Fine          | inside                        | Core domain records managed by the system                                       |
| Database                           | inside                        | Internal persistence component                                                  |
| Self-service kiosk / Desk terminal | not an actor                  | UI channels used by Members; replaceable without changing system purpose        |
| Library director                   | not an actor                  | Offstage stakeholder who wants reports/goals but never directly operates the UI |

## Actors

| Id  | Actor                   | Kind (person/system) | Primary / supporting | Goals or service                                                  | From      |
| --- | ----------------------- | -------------------- | -------------------- | ----------------------------------------------------------------- | --------- |
| A1  | Member (Student, Staff) | person               | primary              | borrow, return, reserve, pay fine, view account, search catalogue | R1–R5, R9 |
| A2  | Librarian               | person               | primary              | manage catalogue, extend loan, waive fine                         | R6, R7    |
| A3  | Visitor (anonymous)     | person               | primary              | search catalogue                                                  | R9        |
| A4  | University IdP          | system               | supporting           | authenticates the university card via OpenID Connect              | R1, R10   |
| A5  | CampusPay               | system               | supporting           | collects online fine payments                                     | R5        |
| A6  | Mail relay              | system               | supporting           | delivers notification e-mails                                     | R8        |
| A7  | Time (`<<time>>`)       | system               | primary (timer)      | triggers scheduled due-date reminders daily at 06:00              | R8        |

## Design Decisions

- **Is the self-service kiosk an actor?** No. Both the kiosk and desk terminal are access channels for the same `Member` role.
- **Is Time an actor?** Yes (`<<time>>`). It models the scheduled daily 06:00 trigger for due-date reminder e-mails (R8) explicitly.
- **Is the anonymous visitor an actor?** Yes. R9 explicitly distinguishes anonymous search-only access from authenticated `Member` access.

## Boundary: "Campus Library System"

- **Inside:** Loan management, reservation queue & 3-day hold logic, fine calculation (0.50/day, >10.00 block), catalogue management, notification scheduling logic, authentication orchestration.
- **Out of scope (with reason):**
  1. Managing university IdP accounts or passwords — owned by University IdP (R10).
  2. Processing refunds or payment disputes — handled inside CampusPay (R5).
  3. Purchasing new titles and supplier invoicing — library procurement process outside this software.
  4. Physical SMTP delivery, spam filtering, and inbox management — owned by the university mail relay (R8).
