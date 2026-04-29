package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.EighthEntity;

import jakarta.transaction.Transactional;


@Repository
public interface EighthRepository extends JpaRepository<EighthEntity, Integer> {

	@Query(value= "select * from residential_indoor_games where facility_id = ?1 and training_centre= ?2 and sanction_order =?3 limit 1", nativeQuery = true)
	public EighthEntity getEighthInstance(int facilityId, int trainingCentre, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value = "delete from residential_indoor_games where facility_id = ?1 and training_centre= ?2 and sanction_order = ?3", nativeQuery = true)
	public void deleteEightInstance(int facilityId, int trainingCentre, String sanctionOrder);

}
