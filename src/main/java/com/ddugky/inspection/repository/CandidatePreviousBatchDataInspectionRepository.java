package com.ddugky.inspection.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidatePreviousBatchDataInspection;

public interface CandidatePreviousBatchDataInspectionRepository
		extends JpaRepository<CandidatePreviousBatchDataInspection, Long> {

	@Query(value = "select * from ddugky_previous_batch_candidate_data_inspection where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	CandidatePreviousBatchDataInspection getInstanceById(int inspectionId, int batchId, String candidateId);

	@Query(value = """
			SELECT NOT EXISTS (SELECT 1 FROM inspection_previous_batch_candidate_details d 
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_previous_batch_candidate_data_inspection i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	boolean checkPreviousBatchDataInspectionInstance(int inspectionId, String orgId);
}
