package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterToiletsWashBasinRepository extends JpaRepository<TrainingCenterToiletsWashBasin, Long> {

	@Query(value="select * from training_center_toilets_wash_basin where tc_id = ?1", nativeQuery = true)
	TrainingCenterToiletsWashBasin getToiletsWashBasinInstance(int tcId);

}
