# Review of library-draft.puml
Rule numbers refer to the checklist in README.md.

| # | Mistake | Rule broken | Fix (PlantUML) |
|---|---|---|---|
| 1 | Database and Kiosk as actors | actors are external roles (3) | delete `actor Database`, `actor Kiosk` |
| 2 | Database drawn inside the boundary | internal parts are not drawn (3) | delete it |
| 3 | Bob (head librarian) as actor | roles, not people (3) | `actor Librarian` |
| 4 | Student and Staff unrelated | shared role needs generalization (4) | `Student --\|> Member`, `Staff --\|> Member` |
| 5 | Triangle at Student | triangle points to the parent (4) | as in row 4 |
| 6 | Email Server on the left | supporting actors right (3) | declare it after the rectangle: `UC10 -- Mail` |
| 7 | No named boundary, "Version 3" box | boundary named and drawn (1) | `rectangle "Campus Library System" { }` |
| 8 | Login includes every use case | include goes base -> included (4) | `UC01 ..> UC11 : <<include>>` |
| 9 | Scan card, Click borrow, Print receipt | a use case is a goal (2) | make them scenario steps |
| 10 | Update loan table, Backup database, Send email, Library | goals, not internals (2) | delete |
| 11 | Borrow book ..> Scan card «extend» | a mandatory step is not an extension (4) | scenario step of UC-01 |
| 12 | Return book ..> Pay fine «include» | not every return has a fine (4) | `UC04 ..> UC02 : <<extend>>` |
| 13 | Chain of includes to show order | no functional decomposition (4) | one use case; order goes in an activity diagram |
| 14 | Search connected to nobody | every use case has an actor (5) | `Visitor -- UC05` |
| 15 | 14 ellipses, 21 arrows, no ids | readable, with ids (5, 6) | 8-12 use cases named `UC-nn` |
