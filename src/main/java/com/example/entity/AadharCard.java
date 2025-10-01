package com.example.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity

public class AadharCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aadharId;
    @NotBlank(message = "Aadhar number is required")
    @NotNull(message = "Aadhar number can't be null bruv")
    @Size(min=12,max=12,message = "Aadhar number must be of 12 digits ")
    @Column(unique = true, nullable = false)
    private String aadharNumber;
    @NotBlank(message = "Address is required")
    private String address;

    // In case of Bi-directional one-to-one, there won't be any parameter.
    @OneToOne
    @JoinColumn(name = "person_id", referencedColumnName = "id")
    @JsonBackReference
    private Person person;

    public AadharCard(String aadharNumber, String address) {
        this.aadharNumber = aadharNumber;
        this.address = address;
    }

    public AadharCard(String aadharNumber, String address, Person person) {
        this.aadharNumber = aadharNumber;
        this.address = address;
        this.person = person;
    }
}
