package com.pragma.aww_service.application.port.in;

import com.pragma.aww_service.domain.model.Person;

public interface SavePersonUseCase {
    Person savePerson(Person person);
}
