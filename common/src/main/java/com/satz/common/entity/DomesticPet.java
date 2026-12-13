package com.satz.common.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "domestic_pet")
public class DomesticPet extends Pet{
    private LocalDate birthDate;

}
