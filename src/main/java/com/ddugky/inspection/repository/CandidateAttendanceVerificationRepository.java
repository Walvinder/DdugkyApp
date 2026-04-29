package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidateAttendanceVerification;

public interface CandidateAttendanceVerificationRepository
		extends JpaRepository<CandidateAttendanceVerification, Long> {

	@Query(value = "select * from ddugky_batch_candidate_attendance_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	CandidateAttendanceVerification getInstanceById(int inspectionId, int batchId, String candidateId);

	@Query(value = "SELECT inspection_id, batch_id, candidate_id, biomatric_attendance_qid, biomatric_attendance, biomatric_attendance_remark, "
			+ "attendance_counselling_qid, attendance_counselling, attendance_counselling_remark, regularly_attend_qid, regularly_attend, regularly_attend_remark "
			+ "FROM ddugky_batch_candidate_attendance_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3  and org_id = ?4", nativeQuery = true)
	List<Object[]> getCandiateAttendanceInspectionDetailsList(int inspectionId, int batchId, String candidateId,
			String orgId);

	@Query(value = """
			SELECT NOT EXISTS (SELECT 1 FROM inspection_ongoing_batch_candidate_details d 
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_batch_candidate_attendance_verification i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	boolean checkCandidateAttendanceFlag(int inspectionId, String orgId);

}
