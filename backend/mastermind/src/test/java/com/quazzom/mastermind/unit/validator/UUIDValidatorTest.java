package com.quazzom.mastermind.unit.validator;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.quazzom.mastermind.exception.RequestInvalidPropertyValueException;
import com.quazzom.mastermind.validator.UUIDValidator;

class UUIDValidatorTest {

    private UUIDValidator validator;

    @BeforeEach
    void setUp() {
        validator = new UUIDValidator();
    }

    @Test
    void validateRequestBodyShouldPassWithValidUuid() {
        assertDoesNotThrow(() -> validator.validateRequestBody("123e4567-e89b-12d3-a456-426614174000"));
    }

    @Test
    void validateRequestBodyShouldThrowWhenUuidIsNull() {
        RequestInvalidPropertyValueException exception = assertThrows(RequestInvalidPropertyValueException.class,
                () -> validator.validateRequestBody(null));

        assertEquals("O UUID não pode ser um valor nulo ou vazio", exception.getMessage());
    }

    @Test
    void validateRequestBodyShouldThrowWhenUuidIsEmpty() {
        RequestInvalidPropertyValueException exception = assertThrows(RequestInvalidPropertyValueException.class,
                () -> validator.validateRequestBody(""));

        assertEquals("O UUID não pode ser um valor nulo ou vazio", exception.getMessage());
    }

    @Test
    void validateRequestBodyShouldThrowWhenUuidIsInvalid() {
        RequestInvalidPropertyValueException exception = assertThrows(RequestInvalidPropertyValueException.class,
                () -> validator.validateRequestBody("uuid-invalido"));

        assertEquals("O UUID informado não é um valor válido. Verifique se ele está correto.", exception.getMessage());
    }
}