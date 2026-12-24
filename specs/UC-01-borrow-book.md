# USE CASE UC-01 — Borrow book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Borrow an available physical copy using a university card.
- **Stakeholders & interests:**
  - Member — wants fast, accurate borrowing and a clear due date.
  - Library — wants accurate inventory and unpaid-fine enforcement.
  - Library director (offstage) — wants self-service adoption and shorter desk queues.
- **Trigger:** Member presents a university card and a copy at a desk terminal or kiosk.
- **Preconditions:**
  - Member possesses an issued university card.
  - The copy exists in the catalogue.
- **Minimal guarantee:** No loan record is created and the copy status remains unchanged.
- **Success guarantee:** A loan record is created with due date set to 28 days from today, copy status is set to `ON_LOAN`, and any matching reservation for this member is marked fulfilled.

## Main Success Scenario

1. Member presents the university card.
2. System authenticates the Member (UC-11 Authenticate, via University IdP).
3. System checks the Member's outstanding fine balance (R4: must be <= 10.00).
4. Member presents the copy identifier.
5. System verifies the copy is `AVAILABLE` and not reserved for another member (R3).
6. System creates the loan record with due date set to 28 days from today.
7. System marks the copy `ON_LOAN` and confirms the due date to the Member.

## Extensions

- **2a. IdP rejects the card:** System denies access and logs the failed attempt; use case fails.
- **3a. Outstanding fine above 10.00 (R4):** System refuses the loan with reason `FINE_LIMIT`, reports the balance due, and offers UC-04 Pay fine; use case fails.
- **5a. Copy reserved for another member (R3):** System refuses the loan with reason `RESERVED` (held for 3 days for the reserving member); use case fails.

## Special Requirements & Business Rules

- **Special requirements:** Kiosk response time under 2 seconds; accessible large-text output.
- **Business rules:** R3 (3-day reservation hold), R4 (0.50/day fine, borrow block above 10.00), R10 (OIDC auth via IdP).
- **Open issues:** OQ-1 — Do Staff receive a longer loan period than Students?
