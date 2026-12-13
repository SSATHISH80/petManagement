package com.satz.common.dto;

import java.util.EnumMap;
import java.util.Map;

import com.satz.common.enums.Gender;
import lombok.Getter;
import lombok.ToString;

/**
 * @author abhishekvermaa10
 */
@ToString
@Getter
public class PetCategoryStatisticsDTO {

    private long total;
    private Map<Gender, PetGenderStatisticsDTO> gender = new EnumMap<>(Gender.class);

    public void incrementTotal(long count) {
        this.total += count;
    }

    public PetGenderStatisticsDTO getOrCreateGender(Gender gender) {
        return this.gender.computeIfAbsent(
                gender, key -> new PetGenderStatisticsDTO());
    }

}
