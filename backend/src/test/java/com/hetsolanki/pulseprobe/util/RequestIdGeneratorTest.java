package com.hetsolanki.pulseprobe.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestIdGeneratorTest {

    @Test
    void shouldGenerateRequestId() {

        String requestId = RequestIdGenerator.generate();

        assertNotNull(requestId);
        assertFalse(requestId.isBlank());

    }

    @Test
    void shouldGenerateUniqueRequestIds() {

        String id1 = RequestIdGenerator.generate();
        String id2 = RequestIdGenerator.generate();

        assertNotEquals(id1, id2);

    }

    @Test
    void shouldGenerateUuidFormat() {

        String requestId = RequestIdGenerator.generate();

        assertDoesNotThrow(() -> java.util.UUID.fromString(requestId));

    }

}