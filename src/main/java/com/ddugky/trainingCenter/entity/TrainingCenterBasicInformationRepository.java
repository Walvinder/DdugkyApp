package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterBasicInformationRepository extends JpaRepository<TrainingCenterBasicInformation, Long> {

	@Query(value = "select * from training_center_basic_info where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterBasicInformation getBasicInformationInstance(int tcId, String sectionOrder);

}
