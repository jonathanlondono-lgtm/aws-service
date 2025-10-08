package com.pragma.aww_service.infraestructure.adapter.in.web.controller;

import com.pragma.aww_service.domain.model.Person;
import com.pragma.aww_service.application.port.in.GetPersonUseCase;
import com.pragma.aww_service.application.port.in.SavePersonUseCase;
import com.pragma.aww_service.infraestructure.adapter.in.web.dto.request.SavePersonRequest;
import com.pragma.aww_service.infraestructure.adapter.in.web.dto.response.PersonResponse;
import com.pragma.aww_service.infraestructure.adapter.in.web.mapper.PersonWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/personas")
@RequiredArgsConstructor
public class PersonController {

    private final SavePersonUseCase savePersonUseCase;
    private final GetPersonUseCase getPersonUseCase;
    private final PersonWebMapper personWebMapper;

    @PostMapping("/guardarpersona")
    public ResponseEntity<PersonResponse> savePerson(@Valid @RequestBody SavePersonRequest request) {
        Person person = personWebMapper.toDomain(request);
        Person savedPerson = savePersonUseCase.savePerson(person);
        PersonResponse response = personWebMapper.toResponse(savedPerson);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/consultarpersona/{identification}")
    public ResponseEntity<PersonResponse> getPerson(@PathVariable String identification) {
        Person person = getPersonUseCase.getPersonByIdentification(identification);
        PersonResponse response = personWebMapper.toResponse(person);
        return ResponseEntity.ok(response);
    }
}
