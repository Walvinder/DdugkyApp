package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.BatchCandidateAttendanceVerificationLog;

public interface BatchCandidateAttendanceVerificationLogRepository
		extends JpaRepository<BatchCandidateAttendanceVerificationLog, Long> {

	@Query(value = """
			SELECT t.id, t.inspection_id, t.batch_id, t.candidate_id, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_batch_candidate_attendance_verification t 
			CROSS JOIN LATERAL (VALUES('attendance_counselling',t.attendance_counselling_qid,
			t.attendance_counselling,t.attendance_counselling_remark),
			('biomatric_attendance',t.biomatric_attendance_qid,t.biomatric_attendance,
			t.biomatric_attendance_remark),('regularly_attend',t.regularly_attend_qid,
			t.regularly_attend,t.regularly_attend_remark)) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
												""", nativeQuery = true)
	List<Object[]> getCandidateAttendanceList(int inspectionId);

	@Query(value = """
			select * from ddugky_batch_candidate_attendance_verification_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""", nativeQuery = true)
	BatchCandidateAttendanceVerificationLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);

}
