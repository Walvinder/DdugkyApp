package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.FacilityProgressStatusEntity;

@Repository
public interface FacilityProgressStatusRepository extends JpaRepository<FacilityProgressStatusEntity, Integer> {

}
