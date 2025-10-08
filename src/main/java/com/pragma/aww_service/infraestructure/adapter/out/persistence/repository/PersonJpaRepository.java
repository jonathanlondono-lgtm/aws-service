package com.pragma.aww_service.infraestructure.adapter.out.persistence.repository;

import com.pragma.aww_service.infraestructure.adapter.out.persistence.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonJpaRepository extends JpaRepository<PersonEntity, Long> {
    Optional<PersonEntity> findByIdentification(String identification);
    boolean existsByIdentification(String identification);
}
