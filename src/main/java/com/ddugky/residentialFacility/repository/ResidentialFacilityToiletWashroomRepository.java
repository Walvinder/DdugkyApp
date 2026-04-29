package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.residentialFacility.requestEntity.ResidentialFacilityToiletWashroomEntity;

public interface ResidentialFacilityToiletWashroomRepository extends JpaRepository<ResidentialFacilityToiletWashroomEntity, Long> {

	@Query(value = "select * from residential_toilet_washroom where facility_id =?1 and training_centre=?2 and sanction_order=?3", nativeQuery = true)
	public ResidentialFacilityToiletWashroomEntity getResidentialFacilityToiletWashroomInstance(int facilityId,
			int trainingCentre, String sanctionOrder);

}
