package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidateRecordVerificationLog;

public interface CandidateRecordVerificationLogRepository extends JpaRepository<CandidateRecordVerificationLog, Long> {

	@Query(value = """
			SELECT t.id,t.inspection_id,t.batch_id,t.candidate_id,v.qid,v.answer,v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_inspection_candidate_record_verification t 
			CROSS JOIN LATERAL (VALUES ('category_proof',  t.category_proof_qid,  t.category_proof,  t.category_proof_remark),
			('education_proof', t.education_proof_qid, t.education_proof, t.education_proof_remark),
			('minority_proof',  t.minority_proof_qid,  t.minority_proof,  t.minority_proof_remark),
			('poverty_proof',   t.poverty_proof_qid,   t.poverty_proof,   t.poverty_proof_remark),
			('pwd_proof',       t.pwd_proof_qid,       t.pwd_proof,       t.pwd_proof_remark)
			) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getCandidateRecordVerificationList(int inspectionId);

	@Query(value ="""
			select * from ddugky_inspection_candidate_record_verification_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""", nativeQuery = true)
	CandidateRecordVerificationLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);

}
