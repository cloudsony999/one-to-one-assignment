package com.example.entity;


import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity

public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is mandatory brooo")
    private String name;
    @Min(value=18,message = "Age must be >= 18")
    private Integer age;

    //In case of uni-directional the mappedBy part won't be there and in case of bidrectional the JoinColumn part won't be there


    @OneToOne(cascade = CascadeType.ALL,mappedBy = "person")
   // @JoinColumn(name = "aadhar_id",referencedColumnName = "aadharId")
    @Valid
    @JsonManagedReference
    private AadharCard card;

    public Person(String name, Integer age, AadharCard card) {
        this.name = name;
        this.age = age;
        this.card = card;
    }
}
