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

| ID    | Name                    | Primary Actor     | Goal                                                         | Requirements |
| ----- | ----------------------- | ----------------- | ------------------------------------------------------------ | ------------ |
| UC-01 | Borrow book             | Member            | Borrow an available copy using a university card             | R1, R4, R10  |
| UC-02 | Return book             | Member            | Return a borrowed copy and close the loan                    | R2, R4, R8   |
| UC-03 | Reserve book            | Member            | Reserve a book currently on loan and get notified when ready | R3, R8, R10  |
| UC-04 | Pay fine                | Member            | Settle an outstanding late-return fine via CampusPay         | R4, R5, R10  |
| UC-05 | Search catalogue        | Member, Visitor   | Search titles and check copy availability                    | R9           |
| UC-06 | View my account         | Member            | View current loans, reservations, and fines                  | R9, R10      |
| UC-07 | Manage catalogue        | Librarian         | Add titles/copies, update details, withdraw damaged copies   | R6           |
| UC-08 | Extend loan             | Librarian         | Extend a loan's due date and record a reason                 | R7           |
| UC-09 | Waive fine              | Librarian         | Waive an outstanding fine and record a reason                | R7           |
| UC-10 | Send due-date reminders | Time (`<<time>>`) | Trigger reminder e-mails 2 days before due dates             | R8           |
