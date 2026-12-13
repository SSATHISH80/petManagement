package com.satz.common.entity;


import com.satz.common.enums.Gender;
import com.satz.common.enums.PetType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * @author abhishekvermaa10
 */

@Entity
@Table(name = "pet_table")
@Getter
@Setter
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "petId")
    private int petId;
    private String petName;
    private String name;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @Enumerated(EnumType.STRING)
    private PetType petType;

}