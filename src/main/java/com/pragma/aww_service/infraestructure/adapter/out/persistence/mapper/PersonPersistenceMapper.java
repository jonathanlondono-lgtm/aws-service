package com.pragma.aww_service.infraestructure.adapter.out.persistence.mapper;

import com.pragma.aww_service.domain.model.Person;
import com.pragma.aww_service.infraestructure.adapter.out.persistence.entity.PersonEntity;
import org.springframework.stereotype.Component;

@Component
public class PersonPersistenceMapper {

    public PersonEntity toEntity(Person person) {
        if (person == null) {
            return null;
        }

        return new PersonEntity(
            person.getId(),
            person.getIdentification(),
            person.getName(),
            person.getEmail()
        );
    }

    public Person toDomain(PersonEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Person(
            entity.getId(),
            entity.getIdentification(),
            entity.getName(),
            entity.getEmail()
        );
    }
}
