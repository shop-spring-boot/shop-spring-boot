USE CASE UC-02  Return book

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Close a loan.
- **Stakeholders:** Member: no further liability. Library: copy available again. Director (offstage): accurate status.
- **Preconditions:** An open loan exists for the copy.
- **Minimal guarantee:** The loan stays open and unchanged if the return cannot be recorded.
- **Success guarantee:** The loan is closed; the copy is AVAILABLE, ON_HOLD or DAMAGED; any fine is recorded.
- **Trigger:** Member hands in a borrowed copy.

## Main success scenario
1. Member presents the university card.
2. System authenticates the Member (UC-11 Authenticate).
3. Member presents the borrowed copy.
4. System finds the open loan.
5. System closes the loan immediately.
6. System marks the copy AVAILABLE.
7. System confirms the return.

## Extensions
- **2a. Card rejected:** nothing changes; use case fails. ****
- **5a. Return is late (R4):** System records a fine of 0.50 per day, e-mails a fine notice (R8) and offers UC-04; rejoin at 6. ****
- **6a. Copy reserved (R3):** System marks it ON_HOLD for 3 days and notifies the reserver (R8); rejoin at 7. ****
- **6b. Copy reported damaged:** System marks it DAMAGED for a Librarian to review; rejoin at 7.****

**Special requirements:** Loan closed immediately (R2).  
**Business rules:** R3, R4  
**Open issues:** Can a kiosk detect damage, or only the desk?
