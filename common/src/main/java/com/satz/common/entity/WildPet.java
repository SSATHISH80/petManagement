package com.satz.common.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
@Table(name = "wild_pet")
public class WildPet extends Pet{
   private String birthPlace;
}
