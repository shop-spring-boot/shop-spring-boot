USE CASE UC-04  Pay fine

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Settle an outstanding fine.
- **Stakeholders:** Member: borrowing restored. Library: money recorded once. Director (offstage): automatic fines.
- **Preconditions:** The Member has an outstanding fine.
- **Minimal guarantee:** The fine stays outstanding unless CampusPay confirms payment; every attempt is recorded.
- **Success guarantee:** The fine is marked PAID with the CampusPay reference.
- **Trigger:** Member asks to pay, directly or after a late return (extends UC-02).

## Main success scenario
1. Member asks to pay outstanding fines.
2. System authenticates the Member (UC-11 Authenticate).
3. System states the amount due.
4. Member confirms the amount.
5. System requests payment from CampusPay.
6. Member completes payment with CampusPay.
7. System receives the payment confirmation.
8. System marks the fine PAID and confirms.

## Extensions
- **2a. Authentication fails:** use case fails. ****
- **7a. CampusPay declines:** System keeps the fine outstanding and informs the Member; use case fails. ****
- **5a. CampusPay unreachable:** System keeps the fine outstanding and asks the Member to try later; use case fails.****

**Special requirements:** Never store card or bank data.  
**Business rules:** R4, R5  
**Open issues:** OQ-1: is cash at the desk accepted?
