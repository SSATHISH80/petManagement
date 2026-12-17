package com.satz.ownermicroservice.service;

import com.satz.common.dto.OwnerDTO;
import com.satz.common.entity.Owner;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "ownerMicroservice")
public interface OwnerFeign {

    @PostMapping
    Integer save(@RequestBody OwnerDTO ownerDTO);
}
