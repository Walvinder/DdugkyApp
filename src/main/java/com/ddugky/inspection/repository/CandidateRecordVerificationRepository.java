package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidateRecordVerification;

public interface CandidateRecordVerificationRepository extends JpaRepository<CandidateRecordVerification, Long> {

	@Query(value = "select * from ddugky_inspection_candidate_record_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	public CandidateRecordVerification getInstanceById(int inspectionId, int batchId, String candidateId);

	@Query(value = "select inspection_id, batch_id, candidate_id,poverty_proof_qid, poverty_proof, poverty_proof_remark,category_proof_qid, category_proof, category_proof_remark, "
			+ "minority_proof_qid, minority_proof, minority_proof_remark, education_proof_qid, education_proof, education_proof_remark, pwd_proof_qid, pwd_proof, pwd_proof_remark "
			+ "from ddugky_inspection_candidate_record_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3  and org_id = ?4", nativeQuery = true)
	public List<Object[]> getCandiateRecordsVerificationList(int inspectionId, int batchId, String candidateId,
			String orgId);

	@Query(value = """
						SELECT NOT EXISTS (SELECT 1 FROM inspection_ongoing_batch_candidate_details d 
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_inspection_candidate_record_verification i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	public boolean checkCandidateRecordVerification(int inspectionId, String orgId);

}
