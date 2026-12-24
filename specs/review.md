# Review of `library-draft.puml`

| #   | Mistake in `library-draft`                                              | Rule Broken (Checklist)                      | Concrete PlantUML Fix                                                    |
| --- | ----------------------------------------------------------------------- | -------------------------------------------- | ------------------------------------------------------------------------ |
| 1   | `Database` and `Kiosk` drawn as actors                                  | Actors are external roles only (3)           | Remove both; DB is inside the boundary, Kiosk is a UI channel            |
| 2   | `Bob (head librarian)` named as actor                                   | Roles, not individuals (3)                   | Rename to `actor Librarian`                                              |
| 3   | `Email Server` drawn on the left side                                   | Supporting actors sit on the right (3)       | Move `actor "Mail relay" as Mail <<system>>` after the rectangle         |
| 4   | `Student` and `Staff` unrelated; triangle at `Student`                  | Generalization triangle points to parent (4) | Add `actor Member`, then `Student --\|> Member` and `Staff --\|> Member` |
| 5   | No named boundary (`"Version 3"` dashed box)                            | Boundary must be drawn and named (1)         | Use `rectangle "Campus Library System" { ... }`                          |
| 6   | `Login` includes every other use case                                   | `<<include>>` points base → included (4)     | Reverse arrows: `UC01 ..> UC11 : <<include>>` (except `UC05 Search`)     |
| 7   | `Scan card`, `Click borrow`, `Print receipt` as ellipses                | Every use case is a user goal (2)            | Remove ellipses; keep as numbered steps inside the UC-01 spec            |
| 8   | `Pay fine -> Calculate fine -> Update loan table -> Send email` chained | No functional decomposition (4)              | Collapse into single use cases; show step order inside the spec          |
| 9   | `Return book ..> Pay fine <<include>>`                                  | Optional behavior must use `<<extend>>` (4)  | Reverse to `UC04 ..> UC02 : <<extend>>\n[fine outstanding]`              |
| 10  | 14 ellipses, `Search` unconnected, no `UC-nn` IDs                       | Readable in 10s with stable IDs (5, 6)       | Consolidate to 12 use cases with `UC-nn` IDs; connect `Visitor -- UC05`  |
