package com.quazzom.mastermind.validator;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.quazzom.mastermind.exception.RequestInvalidPropertyValueException;

@Component
public class UUIDValidator implements RequestValidator<String> {

    @Override
    public void validateRequestBody(String request) {

		if (request == null || request.isEmpty()){
			throw new RequestInvalidPropertyValueException("O UUID não pode ser um valor nulo ou vazio");
		}

        try {
           UUID.fromString(request);
        } catch (IllegalArgumentException e) {
            throw new RequestInvalidPropertyValueException("O UUID informado não é um valor válido. Verifique se ele está correto.");
        }
    }

}
