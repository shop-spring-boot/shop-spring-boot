# Requirements Traceability Matrix

| Req | UC01  | UC02     | UC03 | UC04 | UC05 | UC06 | UC07 | UC08 | UC09 | UC10 | UC11 | UC12 | Test class (JUnit 6)                 |
| --- | ----- | -------- | ---- | ---- | ---- | ---- | ---- | ---- | ---- | ---- | ---- | ---- | ------------------------------------ |
| R1  | x     |          |      |      |      |      |      |      |      |      | x    |      | BorrowBookTest                       |
| R2  |       | x        |      |      |      |      |      |      |      |      |      |      | ReturnBookTest                       |
| R3  | x(5a) | x(6a)    | x    |      |      |      |      |      |      |      |      |      | ReserveBookTest                      |
| R4  | x(3a) | x(4a)    |      | x    |      |      |      |      | x    |      |      |      | PayFineTest                          |
| R5  |       |          |      | x    |      |      |      |      |      |      |      |      | PayFineTest                          |
| R6  |       |          |      |      |      |      | x    |      |      |      |      |      | ManageCatalogueTest                  |
| R7  |       |          |      |      |      |      |      | x    | x    |      |      |      | ExtendLoanTest, WaiveFineTest        |
| R8  |       | x(4a,6a) | x    |      |      |      |      |      |      | x    |      |      | ReminderTest (`Clock.fixed`)         |
| R9  |       |          |      |      | x    | x    |      |      |      |      |      |      | SearchCatalogueTest, ViewAccountTest |
| R10 | x     | x        | x    | x    |      | x    |      |      |      |      | x    |      | AuthenticateTest                     |

## Findings

- **Forward (R → UC):** R8 ("fine issued" e-mail) is covered by UC-02 extension `4a`, and "reservation ready" is covered by UC-02 extension `6a` (both send via Mail relay). No raw requirement is left uncovered.
- **Backward (UC → R):** UC-12 (`Request purchase`) has no numbered raw requirement in `R1–R10`. Logged as **OQ-2** for the library director to confirm a formal requirement ID.
- **UC → Test:** UC-10 (`Send due-date reminders`) depends on wall-clock time; inject `java.time.Clock` and use `Clock.fixed(...)` in tests (as in Chapter 06).

## Scenario Test Methods

- **BorrowBookTest:** `mainSuccessScenario`, `ext2aCardRejected`, `ext3aFineAboveLimit`, `ext5aCopyReserved`
- **ReturnBookTest:** `mainSuccessScenario`, `ext4aLateReturnCreatesFine`, `ext5aCopyDamaged`, `ext6aCopyHeldForReservation`
- **PayFineTest:** `mainSuccessScenario`, `ext6aCampusPayDeclined`, `ext6bCampusPayUnreachable`
