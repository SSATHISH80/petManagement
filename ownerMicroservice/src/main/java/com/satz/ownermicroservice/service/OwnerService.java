package com.satz.ownermicroservice.service;

import com.satz.common.dto.OwnerDTO;
import com.satz.common.exception.OwnerNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


/**
 * @author abhishekvermaa10
 */
public interface OwnerService {

    Integer saveOwner(OwnerDTO ownerDTO);

    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;

    void deleteOwner(int ownerId) throws OwnerNotFoundException;

    Page<OwnerDTO> findAllOwners(Pageable pageable);

}