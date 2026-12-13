package com.satz.common.mapper;

import com.satz.common.dto.DomesticPetDTO;
import com.satz.common.dto.OwnerDTO;
import com.satz.common.dto.PetDTO;
import com.satz.common.dto.WildPetDTO;
import com.satz.common.entity.DomesticPet;
import com.satz.common.entity.Owner;
import com.satz.common.entity.Pet;
import com.satz.common.entity.WildPet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

/**
 * @author abhishekvermaa10
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OwnerMapper {

    String UNSUPPORTED_PET_INSTANCE = "Unsupported pet instance: %s";

    @Mapping(source = "petDTO", target = "pet")
    Owner ownerDTOToOwner(OwnerDTO ownerDTO);

    default Pet petDTOToPet(PetDTO petDTO) {
        return switch (petDTO) {
            case DomesticPetDTO domesticPetDTO -> domesticPetDTOToDomesticPet(domesticPetDTO);
            case WildPetDTO wildPetDTO -> wildPetDTOToWildPet(wildPetDTO);
            default -> throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, petDTO.getClass()));
        };
    }

    DomesticPet domesticPetDTOToDomesticPet(DomesticPetDTO domesticPetDTO);

    WildPet wildPetDTOToWildPet(WildPetDTO wildPetDTO);

    @Mapping(source = "pet", target = "petDTO")
    OwnerDTO ownerToOwnerDTO(Owner owner);

    default PetDTO petToPetDTO(Pet pet) {
        return switch (pet) {
            case DomesticPet domesticPet -> domesticPetToDomesticPetDTO(domesticPet);
            case WildPet wildPet -> wildPetToWildPetDTO(wildPet);
            default -> throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass()));
        };
    }

    DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);

    WildPetDTO wildPetToWildPetDTO(WildPet wildPet);

}