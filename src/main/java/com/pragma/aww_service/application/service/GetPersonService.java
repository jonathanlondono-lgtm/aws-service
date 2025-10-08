package com.pragma.aww_service.application.service;

import com.pragma.aww_service.domain.exception.PersonNotFoundException;
import com.pragma.aww_service.domain.model.Person;
import com.pragma.aww_service.application.port.in.GetPersonUseCase;
import com.pragma.aww_service.application.port.out.PersonRepositoryPort;
import com.pragma.aww_service.domain.util.PersonMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetPersonService implements GetPersonUseCase {

    private final PersonRepositoryPort personRepositoryPort;

    @Override
    public Person getPersonByIdentification(String identification) {
        if (identification == null || identification.trim().isEmpty()) {
            throw new IllegalArgumentException(PersonMessages.INVALID_IDENTIFICATION);
        }

        return personRepositoryPort.findByIdentification(identification)
                .orElseThrow(() -> new PersonNotFoundException(
                    String.format(PersonMessages.PERSON_NOT_FOUND, identification)
                ));
    }
}
