package com.example.controller;

import com.example.entity.Person;
import com.example.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("persons")
public class PersonController {
    @Autowired
    private PersonService personService;

    @PostMapping
    public ResponseEntity<Person> createPerson(@Valid @RequestBody Person person) {
        return new ResponseEntity<>(personService.createPerson(person),
                HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
        return new ResponseEntity<>(personService.getAllPersons(), HttpStatus.OK);
    }
    @GetMapping("{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable Long id) {
        return new ResponseEntity<>(personService.getPersonById(id), HttpStatus.OK);
    }
    @PatchMapping("{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable Long id,@Valid @RequestBody Person person) {
        return new ResponseEntity<>(personService.updatePerson(id, person), HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<String> deletePersonById(@PathVariable Long id) {
        personService.deletePersonById(id);
        return new ResponseEntity<>("Person with id: "+id+" has been deleted",HttpStatus.OK);
    }
}
