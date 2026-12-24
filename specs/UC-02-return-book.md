# USE CASE UC-02 — Return book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Return a borrowed copy and close its active loan immediately.
- **Stakeholders & interests:**
  - Member — wants immediate confirmation that the loan is closed.
  - Library — wants accurate stock status and automatic late-fine tracking.
  - Library director (offstage) — wants fewer enquiries about whether returned books are closed.
- **Trigger:** Member presents a borrowed copy at a desk terminal or kiosk.
- **Preconditions:**
  - An active loan exists for the returned copy.
- **Minimal guarantee:** Existing loan and fine records remain consistent and unaltered on failure.
- **Success guarantee:** Loan is closed with return timestamp; copy is `AVAILABLE` (or `HELD` if reserved for another member, or `DAMAGED` if reported); any overdue fine is recorded and notifications are queued.

## Main Success Scenario

1. Member presents the university card.
2. System authenticates the Member (UC-11 Authenticate, via University IdP).
3. Member presents the borrowed copy.
4. System locates the active loan for the copy and checks whether the return date exceeds the due date.
5. System closes the loan immediately and records the return timestamp (R2).
6. System checks for pending reservations on the title (R3) and marks the copy `AVAILABLE`.
7. System confirms the return to the Member.

## Extensions

- **4a. Return is overdue (R4):** System calculates the fine at 0.50 per day late, creates an unpaid fine record, queues a fine-issued e-mail via Mail relay (R8), and invokes extension point `fine outstanding` (offers UC-04 Pay fine).
- **5a. Copy is reported damaged:** System marks the copy `DAMAGED` instead of `AVAILABLE` and flags it for Librarian review (UC-07).
- **6a. Copy has an active reservation (R3):** System sets copy status to `HELD` for 3 days and queues a reservation-ready e-mail via Mail relay (R8).

## Special Requirements & Business Rules

- **Special requirements:** Return confirmation issued within 2 seconds.
- **Business rules:** R2 (immediate loan closure), R3 (3-day hold), R4 (0.50/day fine), R8 (mail relay notifications).
