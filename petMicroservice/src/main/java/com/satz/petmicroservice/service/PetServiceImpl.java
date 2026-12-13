package com.satz.petmicroservice.service;


import java.util.List;

import com.satz.common.dto.PetCategoryStatisticsDTO;
import com.satz.common.dto.PetGenderStatisticsDTO;
import com.satz.common.dto.PetStatisticsDTO;
import com.satz.common.enums.Gender;
import com.satz.common.enums.PetType;
import com.satz.petmicroservice.repository.PetRepository;
import org.springframework.stereotype.Service;


import lombok.RequiredArgsConstructor;

/**
 * @author abhishekvermaa10
 */
@RequiredArgsConstructor
@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;

    @Override
    public PetStatisticsDTO getStatistics() {
        PetStatisticsDTO petStatisticsDTO = new PetStatisticsDTO();
        List<Object[]> rows = petRepository.fetchStatistics();
        for (Object[] row : rows) {
            String category = (String) row[0];
            Gender gender = (Gender) row[1];
            PetType type = (PetType) row[2];
            long count = (Long) row[3];
            petStatisticsDTO.incrementTotal(count);
            PetCategoryStatisticsDTO petCategoryStatisticsDTO = petStatisticsDTO.getOrCreateCategory(category);
            petCategoryStatisticsDTO.incrementTotal(count);
            PetGenderStatisticsDTO petGenderStatisticsDTO = petCategoryStatisticsDTO.getOrCreateGender(gender);
            petGenderStatisticsDTO.incrementTotal(count);
            petGenderStatisticsDTO.mergeOrCreateType(type, count);
        }
        return petStatisticsDTO;
    }

}