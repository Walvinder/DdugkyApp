package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.TenthRequestEntity;

@Repository
public interface TenthRepository extends JpaRepository<TenthRequestEntity, Integer> {

	@Query(value = "select * from residential_infrastructure_support where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3", nativeQuery = true)
	public TenthRequestEntity getTenthRequestInstance(int trainingCentre, String sanctionOrder, int facilityId);
 
}
