package com.satz.petmicroservice.service;


import com.satz.common.dto.PetStatisticsDTO;

/**
 * @author abhishekvermaa10
 */
public interface PetService {

    PetStatisticsDTO getStatistics();

}