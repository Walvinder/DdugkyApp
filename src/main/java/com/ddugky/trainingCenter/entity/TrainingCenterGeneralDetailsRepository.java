package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterGeneralDetailsRepository extends JpaRepository<TrainingCenterGeneralDetails, Long> {

	@Query(value="select * from training_center_general_details where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterGeneralDetails getTrainingCenterInstance(int tcId, String sanctionOrder);

}
