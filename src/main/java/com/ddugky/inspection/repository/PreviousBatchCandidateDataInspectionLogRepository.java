package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.PreviousBatchCandidateDataInspectionLog;

public interface PreviousBatchCandidateDataInspectionLogRepository
		extends JpaRepository<PreviousBatchCandidateDataInspectionLog, Long> {
	
	@Query(value = """
			SELECT  t.id, t.inspection_id, t.batch_id, t.candidate_id, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code, 
			t.created_on, t.created_by FROM public.ddugky_previous_batch_candidate_data_inspection t CROSS JOIN LATERAL( 
			VALUES ('external_assessment', t.external_assessment_qid, t.external_assessment, t.external_assessment_remark), 
			('passed_failed', t.passed_failed_qid, t.passed_failed, t.passed_failed_remark), 
			('received_certificate', t.received_certificate_qid, t.received_certificate, t.received_certificate_remark), 
			('ojt_joined', t.ojt_joined_qid, t.ojt_joined, t.ojt_joined_remark), 
			('ojt_certificate_received', t.ojt_certificate_received_qid, t.ojt_certificate_received, t.ojt_certificate_received_remark), 
			('ojt_entitlement_received', t.ojt_entitlement_received_qid, t.ojt_entitlement_received, t.ojt_entitlement_received_remark), 
			('ojt_verification', t.ojt_verification_qid, t.ojt_verification, t.ojt_verification_remark), 
			('performance_evaluation_plan', t.performance_evaluation_plan_qid, t.performance_evaluation_plan, t.performance_evaluation_plan_remark), 
			('got_offer_letter', t.got_offer_letter_qid, t.got_offer_letter, t.got_offer_letter_remark), 
			('job_joined', t.job_joined_qid, t.job_joined, t.job_joined_remark), 
			('match_with_minimum_wages_of_the_state', t.match_with_minimum_wages_of_the_state_qid, t.match_with_minimum_wages_of_the_state, t.match_with_minimum_wages_of_the_state_remark), 
			('candidate_current_status', t.candidate_current_status_qid, t.candidate_current_status, t.candidate_current_status_remark), 
			('pss_amount_disbursed_to_the_candidate', t.pss_amount_disbursed_to_the_candidate_qid, t.pss_amount_disbursed_to_the_candidate, t.pss_amount_disbursed_to_the_candidate_remark) 
			) AS v(question_type, qid, answer, remark) where inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getPreviousBatchDataInspectionList(int inspectionId);

	@Query(value = """
			select * from ddugky_previous_batch_candidate_data_inspection_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""", nativeQuery = true)
	PreviousBatchCandidateDataInspectionLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);


}
