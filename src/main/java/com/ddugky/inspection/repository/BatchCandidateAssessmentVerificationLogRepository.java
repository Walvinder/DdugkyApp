package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.BatchCandidateAssessmentVerificationLog;

public interface BatchCandidateAssessmentVerificationLogRepository
		extends JpaRepository<BatchCandidateAssessmentVerificationLog, Long> {

	@Query(value = """
			SELECT t.id, t.inspection_id, t.batch_id, t.candidate_id, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_batch_candidate_assessment_verification t 
			CROSS JOIN LATERAL (VALUES('actual_and_revaluation_marks_difference',
			t.actual_and_revaluation_marks_difference_qid,
			t.actual_and_revaluation_marks_difference,
			t.actual_and_revaluation_marks_difference_remark),
			('camera_verified',
			t.camera_verified_qid,
			t.camera_verified,
			t.camera_verified_remark),
			('malpractices_observed',
			t.malpractices_observed_qid,
			t.malpractices_observed,
			t.malpractices_observed_remark),
			('present_assessment',
			t.present_assessment_qid,
			t.present_assessment,
			t.present_assessment_remark),
			('retest_marks_difference',
			t.retest_marks_difference_qid,
			t.retest_marks_difference,
			t.retest_marks_difference_remark),
			('seriousness',
			t.seriousness_qid,
			t.seriousness,
			t.seriousness_remark)) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
									""", nativeQuery = true)
	List<Object[]> getCandidateAssessmentList(int inspectionId);

	@Query(value = """
			select * from ddugky_batch_candidate_assessment_verification_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""", nativeQuery = true)
	BatchCandidateAssessmentVerificationLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);

}
