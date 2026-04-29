package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidateAssessmentInspection;

public interface CandidateAssessmentInspectionRepository extends JpaRepository<CandidateAssessmentInspection, Long> {

	@Query(value = "select * from ddugky_batch_candidate_assessment_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	CandidateAssessmentInspection getInstanceById(int inspectionId, int batchId, String candidateId);

	@Query(value = "select inspection_id, batch_id, candidate_id, present_assessment_qid, present_assessment, present_assessment_remark, camera_verified_qid,  "
			+ "camera_verified, camera_verified_remark, seriousness_qid, seriousness, seriousness_remark, malpractices_observed_qid, malpractices_observed, "
			+ "malpractices_observed_remark, actual_and_revaluation_marks_difference_qid, actual_and_revaluation_marks_difference,  "
			+ "actual_and_revaluation_marks_difference_remark, retest_marks_difference_qid, retest_marks_difference, retest_marks_difference_remark "
			+ "from ddugky_batch_candidate_assessment_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and org_id = ?4", nativeQuery = true)
	List<Object[]> getCandidateAssessmentInspectionList(int inspectionId, int batchId, String candidateId,
			String orgId);

	@Query(value = """
			SELECT NOT EXISTS (SELECT 1 FROM inspection_ongoing_batch_candidate_details d  
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_batch_candidate_assessment_verification i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	boolean checkCandidateAssessmentFlag(int inspectionId, String orgId);

}
