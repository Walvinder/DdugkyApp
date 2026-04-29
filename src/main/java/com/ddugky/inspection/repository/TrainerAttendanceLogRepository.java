package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.TrainerAttendanceLog;

public interface TrainerAttendanceLogRepository extends JpaRepository<TrainerAttendanceLog, Long> {

	@Query(value = """
			SELECT  t.id, t.inspection_id, t.trainer_code, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,t.created_on, t.created_by 
			FROM public.ddugky_inspection_trainer_attendance t CROSS JOIN LATERAL(
			VALUES('trainer_attendance_match', t.trainer_attendance_match_qid, t.trainer_attendance_match, t.trainer_attendance_match_remark),
			('trainer_counselling_arranged', t.trainer_counselling_arranged_qid, t.trainer_counselling_arranged, t.trainer_counselling_arranged_remark),
			('trainer_entry_exit_aclp', t.trainer_entry_exit_aclp_qid, t.trainer_entry_exit_aclp, t.trainer_entry_exit_aclp_remark),
			('replacement_arrangement', t.replacement_arrangement_qid, t.replacement_arrangement, t.replacement_arrangement_remark) 
			) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getTrainerAttendanceList(int inspectionId);

	@Query(value = """
			select * from ddugky_inspection_trainer_attendance_log where inspection_id = ?1 and trainer_code = ?2 and question_id = ?3
			""", nativeQuery = true)
	TrainerAttendanceLog getInstanceByIds(int inspectionId, int trainerCode, int questionId);

}
