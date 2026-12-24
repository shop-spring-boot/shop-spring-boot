# USE CASE UC-04 — Pay fine

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Settle an outstanding fine online via CampusPay.
- **Stakeholders & interests:**
  - Member — wants to clear fines and restore borrowing privileges.
  - Library — wants timely, reconciled fine collection.
  - CampusPay — wants valid payment requests and accurate transaction references.
  - Library director (offstage) — wants reduced unpaid fine balances.
- **Trigger:** Member initiates payment directly or through the `fine outstanding` extension in UC-02.
- **Preconditions:**
  - Member has at least one unpaid fine record.
- **Minimal guarantee:** No fine is marked `PAID` unless CampusPay confirms settlement.
- **Success guarantee:** Fine is marked `PAID` with payment reference, Member balance is reduced, and the borrowing block lifts once remaining balance <= 10.00 (R4).

## Main Success Scenario

1. Member presents the university card or accesses their account.
2. System authenticates the Member (UC-11 Authenticate, via University IdP).
3. System retrieves and presents the unpaid fine(s) and total amount due.
4. Member selects the fine(s) to pay and confirms online payment.
5. System requests payment authorization from CampusPay (R5).
6. CampusPay confirms successful payment and returns a transaction reference.
7. System marks the fine(s) `PAID`, stores the reference, and confirms payment to the Member.

## Extensions

- **6a. CampusPay declines payment:** System reports the decline reason and leaves the fine `UNPAID`; use case fails.
- **6b. CampusPay unreachable or times out:** System records the attempt as pending/failed, advises the Member to retry later, and leaves the fine `UNPAID`; use case fails.

## Special Requirements & Business Rules

- **Special requirements:** No card or bank credentials are stored by the library system.
- **Business rules:** R4 (borrowing allowed once outstanding fine <= 10.00), R5 (online payment via CampusPay), R10 (OIDC auth via IdP).
