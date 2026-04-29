package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.transaction.Transactional;

public interface TrainingCenterSRLMVerificationRepository extends JpaRepository<TrainingCenterSRLMVerification, Long> {

	@Query(value = "select * from training_center_srlm_verification where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterSRLMVerification getSrlmVerificationInstance(int tcId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_status = 'SS' where id =?1 and sanction_order =?2 ", nativeQuery = true)
	void updateTrainingCenterSrlmSubmissionStatus(int tcId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_status = 'SM' where id =?1 and sanction_order =?2 ", nativeQuery = true)
	void updateTrainingCenterSrlmModifyStatus(int tcId, String sanctionOrder);

}
