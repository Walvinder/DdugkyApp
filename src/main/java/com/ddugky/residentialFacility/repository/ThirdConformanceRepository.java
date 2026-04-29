package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.ThirdConformanceOfStandard;

@Repository
public interface ThirdConformanceRepository extends JpaRepository<ThirdConformanceOfStandard, Integer> {
	

	@Query(value = "select * from residential_conformance where training_centre = ?1 and sanction_order =?2 and facility_id = ?3 ", nativeQuery = true)
	public ThirdConformanceOfStandard getThirdConformanceOfStandardInstanceById(Integer tcId, String sanctionOrder, Integer facilityId);

}
