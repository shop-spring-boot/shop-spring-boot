# Traceability

| Req | UC01 | UC02 | UC03 | UC04 | UC05 | UC06 | UC07 | UC08 | UC09 | UC10 | UC11 | UC12 | UC13 | UC14 | UC15 | UC16 | Test classes |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| R1 | x |  |  |  |  |  |  |  |  |  | x |  |  |  |  |  | BorrowBookTest, AuthenticateTest |
| R2 |  | x |  |  |  |  |  |  |  |  |  |  |  |  |  |  | ReturnBookTest |
| R3 | x (5a) | x (6a) | x |  |  |  |  |  |  |  |  |  |  |  |  |  | BorrowBookTest, ReturnBookTest, ReserveBookTest |
| R4 | x (3a) | x (5a) |  | x |  |  |  |  | x |  |  |  |  |  |  |  | BorrowBookTest, ReturnBookTest, PayFineTest, WaiveFineTest |
| R5 |  |  |  | x |  |  |  |  |  |  |  |  |  |  |  |  | PayFineTest |
| R6 |  |  |  |  |  |  | x |  |  |  |  |  |  |  |  |  | ManageCatalogueTest |
| R7 |  |  |  |  |  |  |  | x | x |  |  |  |  |  |  |  | ExtendLoanTest, WaiveFineTest |
| R8 |  | x (5a, 6a) | x |  |  |  |  |  |  | x |  |  |  |  |  |  | ReturnBookTest, ReserveBookTest, SendDueDateReminderTest |
| R9 |  |  |  |  | x | x |  |  |  |  |  |  |  |  |  |  | SearchCatalogueTest, ViewMyAccountTest |
| R10 | x | x | x | x |  | x | x | x | x |  | x | x | x | x | x |  | BorrowBookTest, ReturnBookTest, ReserveBookTest, PayFineTest, ViewMyAccountTest, ManageCatalogueTest, ExtendLoanTest, WaiveFineTest, AuthenticateTest, RequestPurchaseTest, RequestInterLibraryLoanTest, ReceivePartnerItemTest, ReturnPartnerItemTest |
| R11 |  |  |  |  |  |  |  |  |  |  |  |  | x |  |  |  | RequestInterLibraryLoanTest |
| R12 |  |  |  |  |  |  |  |  |  |  |  |  |  | x | x |  | ReceivePartnerItemTest, ReturnPartnerItemTest |
| R13 |  |  |  |  |  |  |  |  |  |  |  |  |  |  |  | x | LendCopyToPartnerTest |
| R14 |  |  |  |  |  |  |  |  |  |  |  |  | x |  | x | x | RequestInterLibraryLoanTest, ReturnPartnerItemTest, LendCopyToPartnerTest |

ILL requirements: R11 a member may request a title the library does not own. R12 a librarian receives and returns the partner item. R13 the library lends copies to partners. R14 requests go through the consortium ILL Hub API.

## Findings
- **R -> UC:** all of R1-R14 are covered. The fine-issued e-mail (R8) had no obvious home; it is now step 5a of UC-02.
- **UC -> R:** UC-12 has no numbered requirement (director interview only). Open question OQ-3: confirm it with the product owner.
- **UC -> test:** every use case has a class. UC-10 depends on time: inject a fixed java.time.Clock in tests.

## Scenario methods
- BorrowBookTest: mainSuccessScenario, ext2aCardRejected, ext3aFineAboveLimit, ext5aCopyReserved
- ReturnBookTest: mainSuccessScenario, ext2aCardRejected, ext5aLateReturn, ext6aCopyReserved, ext6bCopyDamaged
- PayFineTest: mainSuccessScenario, ext2aAuthenticationFails, ext5aCampusPayUnreachable, ext7aPaymentDeclined
- RequestInterLibraryLoanTest: mainSuccessScenario, ext3aTitleNotAvailable, ext5aHubUnreachable
