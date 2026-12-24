package edu.itc.library.usecases;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("UC-04") @Tag("R4") @Tag("R5") @Tag("R10")
@DisplayName("UC-04 Pay fine")
class PayFineTest {

    @Test @DisplayName("main success scenario: fine marked PAID via CampusPay")
    void mainSuccessScenario() { fail("not implemented"); }

    @Test @DisplayName("6a CampusPay declines payment")
    void ext6aCampusPayDeclined() { fail("not implemented"); }

    @Test @DisplayName("6b CampusPay unreachable or timeout")
    void ext6bCampusPayUnreachable() { fail("not implemented"); }
}
    