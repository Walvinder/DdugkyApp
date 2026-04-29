package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.NinthFormRequestEntity;

@Repository
public interface NinthFormRepository extends JpaRepository<NinthFormRequestEntity, Integer> {

	@Query(value = "select * from residential_hostel_facility where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3", nativeQuery = true)
	public NinthFormRequestEntity getNinthFormRequestInstance(int trainingCentre, String sanctionOrder, int facilityId);

}
