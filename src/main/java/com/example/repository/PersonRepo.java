package com.example.repository;


import com.example.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PersonRepo extends JpaRepository<Person,Long> {

    @Query("Select p from Person p where p.name=:name")
    Optional<Person> findByName(String name);

    @Query("Select p from Person p where p.card.aadharNumber=:aadharNumber")
    Optional<Person> findByAadharNumber( String aadharNumber);
}
