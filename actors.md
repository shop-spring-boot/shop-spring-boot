# Actors and boundary - Campus Library System
## Candidates
| Noun from R1-R10 | Verdict | Reason |
|---|---|---|
| Student, Staff | actor | roles that use the system |
| Member | actor | common role of Student and Staff |
| Librarian | actor | maintains catalogue, loans, fines |
| Anonymous visitor | actor | searches without identity |
| University IdP | actor | external system |
| CampusPay | actor | external payment system |
| University mail relay | actor | external system |
| Book, Copy | inside | data the system manages |
| Loan, Reservation, Fine | inside | records the system manages |
| Catalogue, Notification | inside | owned by the system |
| Database | not an actor (inside) | internal component |
| Desk terminal, Kiosk | not an actor | a channel / UI, not a role |
| University card | not an actor | a credential |
| Library director | not an actor | stakeholder, never interacts |

## Actors
| Id | Actor | Kind | Primary / supporting | Goals or service | From |
|---|---|---|---|---|---|
| A1 | Member (Student, Staff) | person | primary | borrow, return, reserve, pay, view account | R1-R5, R9 |
| A2 | Librarian | person | primary | manage catalogue, extend loan, waive fine | R6, R7 |
| A3 | Visitor (anonymous) | person | primary | search catalogue | R9 |
| A4 | Time | system (time trigger) | primary | starts due-date reminders | R8 |
| A5 | University IdP | system | supporting | authenticates the card | R10 |
| A6 | CampusPay | system | supporting | collects fine payments | R5 |
| A7 | Mail relay | system | supporting | delivers e-mail | R8 |

## Boundary: "Campus Library System"
Inside: loans, reservations, fines, catalogue, notification logic.

Out of scope:
1. Managing IdP accounts: the university IdP owns them.
2. Refunds inside CampusPay: handled by the payment provider.
3. Purchasing new titles: a procurement process (we only record requests).
4. Delivering e-mail: the mail relay does this.
5. Issuing university cards: done by the university.

## Decisions
- **Kiosk:** not an actor. It is one way a Member reaches the system.
- **Time:** an actor. Nobody else triggers the reminder.
- **Anonymous visitor:** an actor. It has its own goal (search) with no identity.
