package com.hetsolanki.pulseprobe.validator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UrlValidatorImplTest {

    private UrlValidatorImpl validator;

    @BeforeEach
    void setUp() {
        validator = new UrlValidatorImpl();
    }

    @Test
    void shouldAcceptValidHttpsUrl() {

        ValidationResult result =
                validator.validate("https://example.com");

        assertTrue(result.isValid());

    }

    @Test
    void shouldAcceptValidHttpUrl() {

        ValidationResult result =
                validator.validate("http://example.com");

        assertTrue(result.isValid());

    }

    @Test
    void shouldRejectBlankUrl() {

        ValidationResult result =
                validator.validate("");

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.EMPTY_URL,
                result.getError()
        );

    }

    @Test
    void shouldRejectNullUrl() {

        ValidationResult result =
                validator.validate(null);

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.EMPTY_URL,
                result.getError()
        );

    }

    @Test
    void shouldRejectInvalidScheme() {

        ValidationResult result =
                validator.validate("ftp://example.com");

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.INVALID_SCHEME,
                result.getError()
        );

    }

    @Test
    void shouldRejectMalformedUrl() {

        ValidationResult result =
                validator.validate("ht@tp://");

        assertFalse(result.isValid());

    }

    @Test
    void shouldRejectLocalhost() {

        ValidationResult result =
                validator.validate("http://localhost");

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.LOCALHOST,
                result.getError()
        );

    }

    @Test
    void shouldRejectLoopbackIp() {

        ValidationResult result =
                validator.validate("http://127.0.0.1");

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.LOOPBACK,
                result.getError()
        );

    }

    @Test
    void shouldRejectPrivateIp() {

        ValidationResult result =
                validator.validate("http://192.168.1.10");

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.PRIVATE_IP,
                result.getError()
        );

    }

    @Test
    void shouldRejectAnotherPrivateIp() {

        ValidationResult result =
                validator.validate("http://10.0.0.1");

        assertFalse(result.isValid());
        assertEquals(
                ValidationError.PRIVATE_IP,
                result.getError()
        );

    }

}