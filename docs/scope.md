# Campus Library System: Scope

## Purpose and business goals
Replace the spreadsheet and card file for about 6,000 students and 400 staff in two buildings.
- Self-service borrowing and returning (UC-01, UC-02).
- Reservations and automatic fines (UC-03, UC-04).
- A catalogue maintained by librarians (UC-07).
- Fewer "is my book back yet" calls (UC-03, UC-06, UC-10).
- Join the regional consortium (UC-13 to UC-16).

## Actors
Member (Student, Staff), Librarian, Visitor, Partner library (via ILL Hub), University IdP, CampusPay, Mail relay. Time is a trigger for UC-10.

## In scope
| Id | Use case | Primary actor | Goal | Priority |
|---|---|---|---|---|
| UC-01 | Borrow book | Member | Take a copy on loan | Must |
| UC-02 | Return book | Member | Close a loan | Must |
| UC-03 | Reserve book | Member | Queue for a loaned book | Should |
| UC-04 | Pay fine | Member | Settle a fine online | Must |
| UC-05 | Search catalogue | Member, Visitor | Find a title | Must |
| UC-06 | View my account | Member | See loans, reservations, fines | Should |
| UC-07 | Manage catalogue | Librarian | Maintain titles and copies | Must |
| UC-08 | Extend loan | Librarian | Move a due date with a reason | Should |
| UC-09 | Waive fine | Librarian | Cancel a fine with a reason | Should |
| UC-10 | Send due-date reminder | Time | Remind 2 days before due | Should |
| UC-11 | Authenticate | (included) | Verify identity | Must |
| UC-12 | Request purchase | Staff | Suggest a title to buy | Could |
| UC-13 | Request inter-library loan | Member | Get a title from a partner | Should |
| UC-14 | Receive partner item | Librarian | Register an arriving partner item | Should |
| UC-15 | Return partner item | Librarian | Send a partner item back | Should |
| UC-16 | Lend copy to partner | Partner library | Lend our copy to a partner | Could |

## Out of scope
1. IdP account management: owned by the university.
2. Refunds: handled inside CampusPay.
3. Purchasing titles: procurement process; UC-12 only records suggestions.
4. E-mail delivery: the mail relay's job.
5. Issuing university cards: university administration.
6. Physical shipping of partner items (UC-14, UC-15): courier.
7. The ILL Hub itself: run by the consortium.

## Assumptions and dependencies
- University IdP (OpenID Connect) is available for UC-11.
- CampusPay is available for UC-04.
- The ILL Hub API is available and documented for UC-13 to UC-16.
- Mail relay accepts system e-mail (UC-02, UC-03, UC-10).
- Loan period is assumed to be 28 days (UC-01).

## Open questions
| Id | Question | Use case | Owner |
|---|---|---|---|
| OQ-1 | Is cash at the desk accepted? | UC-04 | Library director |
| OQ-2 | Who pays partner shipping? | UC-13, UC-16 | Director with consortium |
| OQ-3 | Is staff purchase request required? | UC-12 | Product owner |
| OQ-4 | Loan period and maximum loans? | UC-01 | Head librarian |
