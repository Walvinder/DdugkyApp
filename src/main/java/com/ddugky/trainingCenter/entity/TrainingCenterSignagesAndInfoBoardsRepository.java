package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterSignagesAndInfoBoardsRepository extends JpaRepository<TrainingCenterSignagesAndInfoBoards, Long> {

	@Query(value="select * from training_center_signages_info_boards where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterSignagesAndInfoBoards getSignagesAndInfoInstance(int tcId, String sanctionOrder);

}
