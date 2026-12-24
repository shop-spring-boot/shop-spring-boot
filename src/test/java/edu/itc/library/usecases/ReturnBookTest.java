package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-02") @Tag("R2") @Tag("R4") @Tag("R8")
@DisplayName("UC-02 Return book")
class ReturnBookTest {

    @Test @DisplayName("main success scenario: loan closed immediately")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("4a overdue return creates fine and offers UC-04")
    void ext4aLateReturnCreatesFine() { fail("not implemented"); }

    @Test @DisplayName("5a copy reported damaged")
    void ext5aCopyDamaged() { fail("not implemented"); }

    @Test @DisplayName("6a copy held for reservation")
    void ext6aCopyHeldForReservation() { fail("not implemented"); }
}
