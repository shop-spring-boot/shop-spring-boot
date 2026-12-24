# Scope Document — ITC Campus Library System (with Inter-Library Loan Consortium)

## 1. Purpose and Business Goals

The ITC Campus Library currently serves roughly 6,000 students and 400 staff across two buildings using spreadsheets and paper card files. This document defines the scope for the new **Campus Library System** and its integration with the regional **Inter-Library Loan (ILL) Consortium** for review at the consortium meeting.

The system targets four measurable business goals:

1. Replace manual desk logging with self-service borrowing and returning at desk terminals and kiosks (`UC-01`, `UC-02`).
2. Reduce unpaid overdue balances and staff phone calls about loan status through automated 0.50/day fines, online payments, and e-mail notifications (`UC-03`, `UC-04`, `UC-06`, `UC-10`).
3. Give librarians direct control over catalogue lifecycle, loan extensions, and fine waivers with full audit reasons (`UC-07`, `UC-08`, `UC-09`).
4. Expand member access to titles owned by regional partner libraries while automating reciprocal lending through the ILL Hub API (`UC-13`–`UC-16`).

## 2. Actors

| Id  | Actor                         | Type                | Role                                                                                       | Use Cases                      |
| --- | ----------------------------- | ------------------- | ------------------------------------------------------------------------------------------ | ------------------------------ |
| A1  | Member (Student / Staff)      | Person (primary)    | Borrows, returns, reserves, pays fines, searches, views account, requests ILL              | UC-01..06, UC-11..13           |
| A2  | Librarian                     | Person (primary)    | Manages catalogue, extends loans, waives fines, processes ILL shipments                    | UC-07..09, UC-14, UC-15        |
| A3  | Visitor (anonymous)           | Person (primary)    | Searches the public catalogue without logging in                                           | UC-05                          |
| A4  | University IdP                | System (supporting) | Authenticates university cards via OpenID Connect                                          | UC-11                          |
| A5  | CampusPay                     | System (supporting) | Processes online fine payments                                                             | UC-04                          |
| A6  | Mail relay                    | System (supporting) | Delivers reminder, reservation-ready, fine-issued, and ILL e-mails                         | UC-02, UC-03, UC-10, UC-13..15 |
| A7  | Time (`<<time>>`)             | System (trigger)    | Triggers daily 06:00 due-date reminder runs                                                | UC-10                          |
| A8  | Partner library (ILL Hub API) | System (both)       | Receives our ILL requests (`UC-13`–`UC-15`) and initiates lending requests to us (`UC-16`) | UC-13..16                      |

## 3. In-Scope Use Cases

| ID    | Name                       | Primary Actor       | One-Line Goal                                                                  | Priority |
| ----- | -------------------------- | ------------------- | ------------------------------------------------------------------------------ | -------- |
| UC-01 | Borrow book                | Member              | Borrow an available copy using a university card (R1, R4, R10)                 | Must     |
| UC-02 | Return book                | Member              | Return a borrowed copy and close the loan immediately (R2, R4, R8)             | Must     |
| UC-03 | Reserve book               | Member              | Reserve a copy on loan and hold it for 3 days when returned (R3, R8, R10)      | Must     |
| UC-04 | Pay fine                   | Member              | Pay an outstanding fine online through CampusPay (R4, R5, R10)                 | Must     |
| UC-05 | Search catalogue           | Member, Visitor     | Search titles and inspect copy availability anonymously or signed in (R9)      | Must     |
| UC-06 | View my account            | Member              | View active loans, reservations, and fines (R9, R10)                           | Must     |
| UC-07 | Manage catalogue           | Librarian           | Add titles/copies, edit metadata, and withdraw damaged copies (R6)             | Must     |
| UC-08 | Extend loan                | Librarian           | Extend a due date while recording a justification reason (R7)                  | Should   |
| UC-09 | Waive fine                 | Librarian           | Waive an unpaid fine while recording a justification reason (R7)               | Should   |
| UC-10 | Send due-date reminders    | Time                | Send e-mail reminders 2 days prior to due dates (R8)                           | Must     |
| UC-11 | Authenticate               | Member _(included)_ | Verify university card identity via University IdP (R1, R10)                   | Must     |
| UC-12 | Request purchase           | Staff               | Submit a suggestion for a new title to acquire                                 | Could    |
| UC-13 | Request inter-library loan | Member              | Request a title not owned locally via the ILL Hub API (R11)                    | Should   |
| UC-14 | Receive partner item       | Librarian           | Check in an incoming partner item and notify the requesting member (R12)       | Should   |
| UC-15 | Return partner item        | Librarian           | Dispatch a borrowed partner item back and flag overdue fines (R13)             | Should   |
| UC-16 | Lend copy to partner       | Partner library     | Accept a partner request, reserve an available copy, and record shipment (R14) | Should   |

## 4. Out of Scope

1. **Managing IdP accounts or passwords** — Owned exclusively by the University IdP (`UC-11`, R10).
2. **Payment refunds and chargebacks** — Handled manually inside CampusPay (`UC-04`, R5).
3. **Physical procurement and supplier invoicing** — Separate university finance workflow outside `UC-07` and `UC-12`.
4. **SMTP delivery, spam filtering, and mailbox hosting** — Managed by the university mail relay (`UC-10`, R8).
5. **Physical courier tracking and customs handling** — Handled outside the ILL Hub API (`UC-14`–`UC-16`).
6. **Digital e-book DRM licensing** — Only physical copies are covered in this release (`UC-01`, `UC-07`).
7. **Consortium billing and inter-library settlement** — Settled offline by finance between partner institutions (`UC-16`).

## 5. Assumptions and Dependencies

- **University IdP (OIDC):** Available during all library operating hours for `UC-11`; library never stores passwords.
- **CampusPay API:** Supports synchronous payment authorization and returns a unique transaction reference (`UC-04`).
- **Mail relay:** Accepts SMTP/API messages from the application server with retry queuing on transient failures (`UC-02`, `UC-03`, `UC-10`, `UC-13`–`UC-15`).
- **ILL Hub API:** Uses mutually authenticated HTTPS with standardized title identifiers (ISBN/OCLC). Outages queue `UC-13` requests for automatic retry.
- **Loan policy baseline:** Default loan period is 28 days, fine rate is 0.50/day, borrowing block threshold is >10.00, and reservation hold window is 3 days.

## 6. Open Questions

| ID   | Question                                                                       | Impacted Use Cases | Owner                  |
| ---- | ------------------------------------------------------------------------------ | ------------------ | ---------------------- |
| OQ-1 | Do Staff receive a longer loan period (e.g., 42 days) than Students (28 days)? | UC-01, UC-08       | Library Director       |
| OQ-2 | What formal requirement ID should cover `UC-12 Request purchase`?              | UC-12              | Product Owner          |
| OQ-3 | What shipping/late fee applies when a partner item is returned overdue?        | UC-15, UC-04       | Consortium Coordinator |
| OQ-4 | What is the maximum number of active ILL requests allowed per member?          | UC-13, UC-06       | Library Director       |
