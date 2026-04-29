package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrainingCenterCCTVComplianceRepository extends JpaRepository<TrainingCenterCCTVComplianceEntity, Long> {

	@Query(value="select * from training_center_ip_enabled_camera where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	TrainingCenterCCTVComplianceEntity getCCTVComplianceInstanceBYTcId(int tcId, String sanctionOrder);

}
