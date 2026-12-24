# Lab-07: ITC Campus Library System
**Name:** Sok Makara (e20230987)  
**Tool:** PlantUML (run with JDK; built here on JDK 21)

## Render
    java -jar tools/plantuml.jar -checkonly diagrams/*.puml
    java -jar tools/plantuml.jar -Playout=smetana -tpng diagrams/*.puml

## Use cases (Task 2; UC-11 and UC-12 added in Task 3)
| Id | Name | Primary actor | Goal | Req |
|----|------|---------------|------|-----|
| UC-01 | Borrow book | Member | Take a copy on loan | R1, R4, R10 |
| UC-02 | Return book | Member | Close a loan | R2, R4, R8 |
| UC-03 | Reserve book | Member | Queue for a book on loan | R3, R8 |
| UC-04 | Pay fine | Member | Settle a fine online | R4, R5 |
| UC-05 | Search catalogue | Member, Visitor | Find a title | R9 |
| UC-06 | View my account | Member | See loans, reservations, fines | R9 |
| UC-07 | Manage catalogue | Librarian | Keep titles and copies correct | R6 |
| UC-08 | Extend loan | Librarian | Move a due date, with reason | R7 |
| UC-09 | Waive fine | Librarian | Cancel a fine, with reason | R7 |
| UC-10 | Send due-date reminder | Time | Warn 2 days before due date | R8 |
| UC-11 | Authenticate (subfunction) | (included) | Prove identity by university card | R10 |
| UC-12 | Request purchase | Staff | Suggest a title to buy | Director interview |

## Relationships (Task 3)
| Relationship | From -> To | Reason | Alternative considered |
|---|---|---|---|
| include | UC-01,02,03,04,06,07,08,09,12 -> UC-11 | R10: same identity steps each time (librarians too) | copy steps into every specification |
| extend | UC-04 -> UC-02 [fine outstanding] | optional, late returns only | include (wrong: not every return has a fine) |
| generalization | Student -> Member | same goals as any member | two unrelated actors (duplicate lines) |
| generalization | Staff -> Member | same goals, plus UC-12 | a role flag with no diagram difference |
| REJECTED | Pay online / Pay at desk -> Pay fine | R5 only gives online payment; cash is not a requirement | open question OQ-1 |
| REJECTED | Member -> Visitor | a direct Member link to search reads more clearly | generalize Member from Visitor |

Counts in library-v2: associations 17, include 9, extend 1, generalization 2.

## Diagram checklist
(Rebuilt from the lab text, as the slides were not available. Compare with your slides.)
- [x] 1. Boundary is named and drawn
- [x] 2. Every use case is a goal (UC-11 is the one shared subfunction)
- [x] 3. Actors are external roles; primary left, supporting right
- [x] 4. Relationship arrows point the right way; no functional decomposition
- [x] 5. Readable: 8-12 verb + object use cases
- [x] 6. Every use case has an id

## ILL extensions (challenge)
- UC-13 3a, title not available: same goal and steps up to the Hub check, so it is a scenario extension, not a new use case.
- UC-15, partner item overdue: only happens when the due date passes, and is part of returning the item.
