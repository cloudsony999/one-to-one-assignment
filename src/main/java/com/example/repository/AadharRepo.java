package com.example.repository;

import com.example.entity.AadharCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AadharRepo extends JpaRepository<AadharCard,Long> {
    @Query("SELECT x FROM AadharCard x WHERE x.person.name =:name")
    Optional<AadharCard> findByPersonName(String name);

}
