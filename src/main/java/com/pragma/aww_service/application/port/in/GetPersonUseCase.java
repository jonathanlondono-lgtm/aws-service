package com.pragma.aww_service.application.port.in;

import com.pragma.aww_service.domain.model.Person;

public interface GetPersonUseCase {
    Person getPersonByIdentification(String identification);
}
