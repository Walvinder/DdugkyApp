package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterDescriptionOtherAreasRepository extends JpaRepository<TrainingCenterDescriptionOtherAreas, Long> {

	@Query(value="select * from training_center_description_other_areas where tc_id = ?1", nativeQuery = true)
	TrainingCenterDescriptionOtherAreas getDescriptionOtherAreasInstance(int tcId);

}
