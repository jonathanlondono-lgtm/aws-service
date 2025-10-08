package com.pragma.aww_service.infraestructure.adapter.out.persistence.adapter;

import com.pragma.aww_service.domain.exception.PersonAlreadyExistsException;
import com.pragma.aww_service.domain.model.Person;
import com.pragma.aww_service.application.port.out.PersonRepositoryPort;
import com.pragma.aww_service.infraestructure.adapter.out.persistence.entity.PersonEntity;
import com.pragma.aww_service.infraestructure.adapter.out.persistence.mapper.PersonPersistenceMapper;
import com.pragma.aww_service.infraestructure.adapter.out.persistence.repository.PersonJpaRepository;
import com.pragma.aww_service.domain.util.PersonMessages;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PersonPersistenceAdapter implements PersonRepositoryPort {

    private final PersonJpaRepository personJpaRepository;
    private final PersonPersistenceMapper personPersistenceMapper;

    @Override
    public Person save(Person person) {
        try {
            PersonEntity entity = personPersistenceMapper.toEntity(person);
            PersonEntity savedEntity = personJpaRepository.save(entity);
            return personPersistenceMapper.toDomain(savedEntity);
        } catch (DataIntegrityViolationException ex) {
            // Traduce la excepción de la base de datos a una excepción de dominio clara
            throw new PersonAlreadyExistsException(
                    String.format(PersonMessages.PERSON_ALREADY_EXISTS, person.getIdentification())
            );
        }
    }

    @Override
    public Optional<Person> findByIdentification(String identification) {
        return personJpaRepository.findByIdentification(identification)
                .map(personPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByIdentification(String identification) {
        return personJpaRepository.existsByIdentification(identification);
    }
}
