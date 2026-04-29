package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterCommonEquipmentRepository extends JpaRepository<TrainingCenterCommonEquipment, Long> {

	@Query(value = "select * from training_center_common_equipment where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterCommonEquipment getCommonEquipmentInstance(int tcId, String sanctionOrder);

}
