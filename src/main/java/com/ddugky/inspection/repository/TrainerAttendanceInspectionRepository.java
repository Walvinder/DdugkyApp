package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.TrainerAttendanceInspection;

public interface TrainerAttendanceInspectionRepository extends JpaRepository<TrainerAttendanceInspection, Long> {

	@Query(value = "select * from ddugky_inspection_trainer_attendance where inspection_id = ?1 and trainer_code = ?2", nativeQuery = true)
	TrainerAttendanceInspection getInstanceById(int inspectionId, int trainerCode);

	@Query(value = """
			SELECT inspection_id,trainer_code,trainer_attendance_match_qid, trainer_attendance_match, trainer_attendance_match_remark,  
			trainer_counselling_arranged_qid, trainer_counselling_arranged, trainer_counselling_arranged_remark,trainer_entry_exit_aclp_qid, 
			trainer_entry_exit_aclp, trainer_entry_exit_aclp_remark, replacement_arrangement_qid, replacement_arrangement, replacement_arrangement_remark  
			FROM ddugky_inspection_trainer_attendance where inspection_id = ?1 and trainer_code = ?2 and org_id = ?3
			""", nativeQuery = true)
	List<Object[]> getTrainerAttendanceInspectionDetailsList(int inspectionId, int trainerCode, String orgId);

	@Query(value = """
			select  count(distinct(trainer_code))::integer as noOfTrainer from ddugky_batch_trainer_detail bt 
			left join ddugky_batch_registration br on bt.batch_id = br.batch_id 
			left join stakeholder_onboarding so on bt.trainer_code = so.stakeholder_onboarding_id 
			left join mst_user mu on mu.hr_id::integer = so.stakeholder_onboarding_id 
			where (CURRENT_DATE between br.batch_start_date and coalesce(br.batch_closer_date, CURRENT_DATE + 1))  
			and mu.active_flag = 'Y' and traning_center_id = ?1
						""", nativeQuery = true)
	int getTrainerCount(int trainingCenterId);

	@Query(value = "select count(trainer_code) = ?1 as trainerexists from ddugky_inspection_trainer_attendance where inspection_id = ?2 and org_id = ?3", nativeQuery = true)
	boolean checkTrainerAttendance(int trainerCount, int inspectionId, String orgId);

}
