package edu.itc.shop.service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;

import static org.junit.jupiter.api.Assertions.assertTrue;

class IdGeneratorTest {

    // Shared across all 200 repetitions. JUnit creates a new test instance per repetition,
    // so the set itself must be static; ConcurrentHashMap.newKeySet() keeps it thread-safe.
    private static final Set<String> seenIds = ConcurrentHashMap.newKeySet();

    private final IdGenerator generator = new IdGenerator();

    @RepeatedTest(value = 200, name = "id {currentRepetition}/{totalRepetitions}")
    void idsAreFormattedCorrectlyAndNeverCollide(RepetitionInfo info) {
        String id = generator.nextOrderId();
        String where = "repetition " + info.getCurrentRepetition() + "/" + info.getTotalRepetitions();

        assertTrue(id.matches("ORD-[0-9A-Z]{8}"), where + ": unexpected id format: " + id);
        assertTrue(seenIds.add(id), where + ": id collided with an earlier repetition: " + id);
    }
}
