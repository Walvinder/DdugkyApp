package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterElectricWiringDetailsRepository extends JpaRepository<TrainingCenterElectricWiringDetails, Long> {

	@Query(value = "select * from training_center_electric_wire_details where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterElectricWiringDetails getElectricWiringInstanceByTcId(int tcId, String sanctionOrder);

}
