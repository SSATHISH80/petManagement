package com.satz.petmicroservice.controller;

import com.satz.common.dto.PetStatisticsDTO;
import com.satz.petmicroservice.service.PetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

/**
 * @author abhishekvermaa10
 */
@RequiredArgsConstructor
@RequestMapping("/pets")
@RestController
public class PetController {

    private final PetService petService;

    @GetMapping("/stats")
    public ResponseEntity<PetStatisticsDTO> getStatistics() {
        PetStatisticsDTO petStatisticsDTO = petService.getStatistics();
        return ResponseEntity.status(HttpStatus.OK).body(petStatisticsDTO);
    }

}