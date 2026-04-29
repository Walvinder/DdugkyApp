package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.FirstFacilityRequestEntity;
@Repository
public interface FirstStepRepository extends JpaRepository<FirstFacilityRequestEntity, Integer> {

	@Query(value = "select * from residential_facility where training_centre =?1 and sanction_order =?2 and res_facility_id =?3 ", nativeQuery = true)
	public FirstFacilityRequestEntity getRfBasicInformationById(int trainingCentre, String sanctionOrder, Long resFacilityId);

}
