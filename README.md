# Lab-07: ITC Campus Library System

- **Tool:** PlantUML (`.puml` + PNG export via Smetana)
- **Java:** JDK 25

## How to Render

```cmd
java -jar tools\plantuml.jar -Playout=smetana -tpng diagrams\<name>.puml
```

To check syntax only:

```cmd
java -jar tools\plantuml.jar -checkonly diagrams\<name>.puml
```

## Use Cases

| ID    | Name                       | Primary Actor       | Goal                                                          | Requirements       |
| ----- | -------------------------- | ------------------- | ------------------------------------------------------------- | ------------------ |
| UC-01 | Borrow book                | Member              | Borrow an available copy using a university card              | R1, R4, R10        |
| UC-02 | Return book                | Member              | Return a borrowed copy and close the loan                     | R2, R4, R8         |
| UC-03 | Reserve book               | Member              | Reserve a book currently on loan and get notified when ready  | R3, R8, R10        |
| UC-04 | Pay fine                   | Member              | Settle an outstanding late-return fine via CampusPay          | R4, R5, R10        |
| UC-05 | Search catalogue           | Member, Visitor     | Search titles and check copy availability                     | R9                 |
| UC-06 | View my account            | Member              | View current loans, reservations, and fines                   | R9, R10            |
| UC-07 | Manage catalogue           | Librarian           | Add titles/copies, update details, withdraw damaged copies    | R6                 |
| UC-08 | Extend loan                | Librarian           | Extend a loan's due date and record a reason                  | R7                 |
| UC-09 | Waive fine                 | Librarian           | Waive an outstanding fine and record a reason                 | R7                 |
| UC-10 | Send due-date reminders    | Time (`<<time>>`)   | Trigger reminder e-mails 2 days before due dates              | R8                 |
| UC-11 | Authenticate               | Member _(included)_ | Authenticate university card via University IdP (OIDC)        | R1, R10            |
| UC-12 | Request purchase           | Staff               | Suggest a new title for the library to acquire                | Director interview |
| UC-13 | Request inter-library loan | Member              | Request a title not owned locally via the ILL Hub API         | R11                |
| UC-14 | Receive partner item       | Librarian           | Check in an incoming partner item and notify the member       | R12                |
| UC-15 | Return partner item        | Librarian           | Return a partner item and handle overdue fines (`UC-04`)      | R13                |
| UC-16 | Lend copy to partner       | Partner library     | Accept a partner request, reserve a copy, and record shipment | R14                |

## Relationship Justification

| Relationship      | From → To                                 | Reason                                                                                         | Alternative Considered                             |
| ----------------- | ----------------------------------------- | ---------------------------------------------------------------------------------------------- | -------------------------------------------------- |
| `<<include>>`     | UC-01, UC-02, UC-03, UC-04, UC-06 → UC-11 | R10: Identity verification is required in every member-authenticated flow with identical steps | Copying IdP steps into 5 specs (duplication)       |
| `<<extend>>`      | UC-04 → UC-02 `[fine outstanding]`        | Optional: only triggered on late returns; UC-02 remains valid without paying immediately       | `<<include>>` (wrong: not every return has a fine) |
| Generalization    | Student, Staff `--\|>` Member             | Share core library goals; Staff adds UC-12 Request purchase                                    | Separate actors with duplicated lines              |
| **Rejected** gen. | Pay online / Pay at desk `--\|>` Pay fine | Flows differ only in one payment step; separate use cases add clutter                          | Kept as extensions inside UC-04 spec               |

## Six-Point Quality Checklist

- [x] System boundary clearly drawn and named `Campus Library System`
- [x] Every use case expresses a user/system goal (verb + object, no UI steps)
- [x] Actors represent external roles only; primary on left, supporting on right
- [x] All `<<include>>`, `<<extend>>`, and generalization arrows point correctly
- [x] Diagram is readable at a glance (12 ellipses, clean grouping, stable `UC-nn` IDs)
- [x] Every requirement (R1–R10) traces to at least one use case and test class

## Challenge: ILL, Packages, Scope & Test Plan

- **Diagrams:** `diagrams/ill.puml` (ILL subsystem), `diagrams/packages.puml` (package overview)
- **Scope document:** `docs/scope.md` (2 pages, `UC-01`–`UC-16`)
- **Traceability:** `traceability.md` (updated with `R11`–`R14`)

### Run Tagged Test Plan Skeleton (JUnit 6)

```cmd
mvnw.cmd -q test -Dgroups=UC-01
mvnw.cmd -q test -Dgroups=UC-13
```

*(Tests fail with `not implemented` as expected—this validates the test plan and tag filtering.)*
