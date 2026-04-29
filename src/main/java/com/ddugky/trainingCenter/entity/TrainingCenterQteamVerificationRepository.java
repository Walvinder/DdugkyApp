package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.transaction.Transactional;

public interface TrainingCenterQteamVerificationRepository extends JpaRepository<TrainingCenterQteamVerification, Long> {

	@Query(value = "select * from training_center_qteam_verification where tc_id = ?1 and sanction_order = ?2", nativeQuery =  true)
	TrainingCenterQteamVerification getQTeamVerificationInstance(int tcId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_status = 'QS' where id =?1 and sanction_order =?2 ", nativeQuery = true)
	void updateTrainingCenterQteamSubmissionStatus(int tcId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_status = 'QM' where id =?1 and sanction_order =?2 ", nativeQuery = true)
	void updateTrainingCenterQteamModifyStatus(int tcId, String sanctionOrder);

}
