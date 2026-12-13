package com.satz.ownermicroservice.repository;


import com.satz.common.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;



/**
 * @author abhishekvermaa10
 */
public interface OwnerRepository extends JpaRepository<Owner, Integer> {

}