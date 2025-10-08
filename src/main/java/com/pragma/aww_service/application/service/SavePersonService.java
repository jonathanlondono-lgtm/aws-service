package com.pragma.aww_service.application.service;

import com.pragma.aww_service.domain.exception.PersonAlreadyExistsException;
import com.pragma.aww_service.domain.model.Person;
import com.pragma.aww_service.application.port.in.SavePersonUseCase;
import com.pragma.aww_service.application.port.out.PersonRepositoryPort;
import com.pragma.aww_service.domain.util.PersonMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SavePersonService implements SavePersonUseCase {

    private final PersonRepositoryPort personRepositoryPort;

    @Override
    public Person savePerson(Person person) {

        if (personRepositoryPort.existsByIdentification(person.getIdentification())) {
            throw new PersonAlreadyExistsException(
                String.format(PersonMessages.PERSON_ALREADY_EXISTS, person.getIdentification())
            );
        }

        return personRepositoryPort.save(person);
    }
}
