package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-01") @Tag("R1") @Tag("R4") @Tag("R10")
@DisplayName("UC-01 Borrow book")
class BorrowBookTest {

    @Test @DisplayName("main success scenario: loan created and copy marked ON_LOAN")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("2a IdP rejects the card")
    void ext2aCardRejected() { fail("not implemented"); }

    @Test @DisplayName("3a outstanding fine above 10.00")
    void ext3aFineAboveLimit() { fail("not implemented"); }

    @Test @DisplayName("5a copy reserved for another member")
    void ext5aCopyReserved() { fail("not implemented"); }
}
