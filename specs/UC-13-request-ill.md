USE CASE UC-13  Request inter-library loan

- **Scope:** Campus Library System (system use case)
- **Level:** User goal
- **Primary actor:** Member
- **Goal:** Obtain a title the campus library does not own.
- **Stakeholders:** Member: gets the title. Library: traceable request. Director (offstage): consortium value.
- **Preconditions:** The title is not in the campus catalogue.
- **Minimal guarantee:** No request is lost.
- **Success guarantee:** A request is recorded and forwarded to the ILL Hub.
- **Trigger:** Member asks for a title.

## Main success scenario
1. Member asks for a title.
2. System authenticates the Member (UC-11 Authenticate).
3. System checks availability with the ILL Hub.
4. Member confirms the request.
5. System forwards the request to the ILL Hub.
6. System confirms the request to the Member.

## Extensions
- **3a. Title not available in the consortium:** System informs the Member by e-mail; use case fails. ****
- **5a. ILL Hub unreachable:** System queues the request for retry; rejoin at 6.****

**Special requirements:** None.  
**Business rules:** R11, R14  
**Open issues:** OQ-2: who pays shipping?
