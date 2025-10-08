package com.pragma.aww_service.application.port.out;

import com.pragma.aww_service.domain.model.Person;
import java.util.Optional;

public interface PersonRepositoryPort {
    Person save(Person person);
    Optional<Person> findByIdentification(String identification);
    boolean existsByIdentification(String identification);
}
