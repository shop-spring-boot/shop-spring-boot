USE CASE UC-01  Borrow book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Take a copy on loan.
- **Stakeholders:** Member: quick, correct loan. Library: only eligible members borrow. Director (offstage): fewer disputes and calls.
- **Preconditions:** The copy is registered in the catalogue. The system is in service.
- **Minimal guarantee:** No loan is created and the copy status is unchanged; the refusal reason is recorded.
- **Success guarantee:** A loan exists with a due date and the copy is ON_LOAN.
- **Trigger:** Member presents a copy and the university card.

## Main success scenario
1. Member presents the university card.
2. System authenticates the Member (UC-11 Authenticate, via University IdP).
3. System verifies that the outstanding fine is not above 10.00.
4. Member presents the copy.
5. System verifies that the copy may be lent to this Member.
6. System records the loan with a due date 28 days ahead.
7. System marks the copy ON_LOAN.
8. System confirms the loan and states the due date.

## Extensions
- **2a. IdP rejects the card:** System refuses; use case fails. ****
- **3a. Outstanding fine above 10.00 (R4):** System refuses with FINE_LIMIT; use case fails. ****
- **5a. Copy reserved for another member (R3):** System refuses with RESERVED; use case fails. ****

**Special requirements:** Confirmation within 3 seconds (assumed); accessible at the kiosk.  
**Business rules:** R3 (hold 3 days), R4 (0.50 per day, block above 10.00)  
**Open issues:** Loan period (28 days assumed) and maximum number of loans.
