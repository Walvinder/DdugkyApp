package com.ddugky.inspection.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.DueDiligenceInspectionFinalSubmission;

public interface DueDiligenceInspectionFinalSubmissionRepository
		extends JpaRepository<DueDiligenceInspectionFinalSubmission, Long> {

	@Query(value = "select * from due_diligence_inspection_final_submission where inspection_id = ?1 and training_center_id = ?2", nativeQuery = true)
	DueDiligenceInspectionFinalSubmission getInstanceById(int inspectionId, int trainingCenterId);

	@Query(value = """
			SELECT totalAdvisory FROM (SELECT inspection_id, SUM(no_count) AS totalAdvisory
			FROM (SELECT inspection_id, COUNT(question_id) AS no_count 
			FROM ddugky_previous_batch_candidate_data_inspection_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_trainer_class_observation_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_standard_form_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_trainer_attendance_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_candidate_record_verification_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_batch_candidate_assessment_verification_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_batch_candidate_attendance_verification_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_residential_facility_verification_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_learning_material_verification_log 
			WHERE answer = 'No' GROUP BY inspection_id
			
			UNION ALL
			SELECT inspection_id, COUNT(question_id) 
			FROM ddugky_inspection_candidate_entitlements_distribution_log 
			WHERE answer = 'No' GROUP BY inspection_id) combined GROUP BY inspection_id)aa where inspection_id = ?1
			""", nativeQuery = true)
	int getTotalAdvisoryRaised(int inspectionId);

}
