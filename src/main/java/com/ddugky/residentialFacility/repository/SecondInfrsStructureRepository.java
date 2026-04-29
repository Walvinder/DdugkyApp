package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.SecondInfrastructureDetails;

@Repository
public interface SecondInfrsStructureRepository extends JpaRepository<SecondInfrastructureDetails, Integer> {

	@Query(value = "select * from residential_infrastructure where training_centre =?1 and sanction_order =?2 and facility_id = ?3", nativeQuery = true)
	public SecondInfrastructureDetails getRfInfraDetailsAndComlianceInstanceById(int trainingCentre, String sanctionOrder, Integer facilityId);

}
