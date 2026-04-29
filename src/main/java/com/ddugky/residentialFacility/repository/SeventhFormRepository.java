package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.SeventhRequestEntity;

@Repository
public interface SeventhFormRepository extends JpaRepository<SeventhRequestEntity, Integer> {

	@Query(value = "select * from residential_non_living where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3", nativeQuery = true)
	SeventhRequestEntity getSeventhRequestInstance(int trainingCentre, String sanctionOrder, int facilityId);

}
