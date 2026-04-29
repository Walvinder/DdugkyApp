package com.ddugky.inspection.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.DueDiligenceUInspectionEntity;

public interface DueDiligenceUInspectionRepository extends JpaRepository<DueDiligenceUInspectionEntity, Long> {

	@Query(value = """
			select di.training_center_id, tc.training_center_name, prn_registration_no, pia_name, di.sanction_order, 
			CASE WHEN inspection_type = 'P' THEN 'Planned' ELSE 'Surprised' END inspectiontype, di.inspection_id,
			di.inspection_code, trim(training_center_nature) residentialtype, to_char(extended_inspection_date, 'DD-MM-YYYY') inspectionDate,
			tc.training_center_id from assign_due_diligence_inspection di inner join sanction_order_details so on di.sanction_order = so.sanction_order_id 
			and so.status = 'Active' inner join training_centers tc on di.training_center_id = tc.id 
			where inspection_status = 'P' and inspector_id= ?1 and extended_inspection_date >= CURRENT_DATE 
									""", nativeQuery = true)
	public List<Object[]> getDueDiligenceInspectionList(String loginId);

	@Query(value = """
			With due_diligence as (select tc.training_center_name, tc.training_center_id, tc.centre_incharge, so.name, tc.mobile_no, tc.email, 
			cr.trade_name ||' ('||final_capacity ||')' as tradencapacity, bi.latitude || ' & '|| bi.longitude as coordinates, 
			sanction_order_id,san.id, sanction_order_doc from training_centers tc 
			left join training_center_basic_info bi on bi.tc_id = tc.id 
			left join training_center_materials tcm  on tcm.training_center_id = tc.id 
			left join course_registration cr on cr.id::varchar = tcm.trade 
			left join stakeholder_onboarding so on tc.centre_incharge = so.stakeholder_onboarding_id::varchar 
			left join sanction_order_details san on san.sanction_order_id = tc.sanction_order where tc.id = ?1 and tc.sanction_order = ?2),
			role_detail as (select role_name, mr.role_cd, login_id from mst_assign_role ar left join mst_role mr on ar.role_cd::varchar = mr.role_cd::varchar  
			where login_id = ?3 limit 1) 
			select dd.training_center_name, dd.training_center_id, dd.centre_incharge, dd.name, dd.mobile_no, dd.email, dd.tradencapacity, dd.coordinates, 
			rd.role_name, sanction_order_id, dd.id, sanction_order_doc 
			from due_diligence dd  cross join role_detail rd
			""", nativeQuery = true)
	public List<Object[]> getDueDiligenceTcDetailsList(int trainingCenterId, String sanctionOrder, String loginId);

	@Query(value = """
			select inspector_id,so.name, to_char(inspection_date,'DD-MM-YYYY') as inspectiondate, inspection_code, inspection_id 
			from assign_due_diligence_inspection ddi left join mst_user mu on mu.login_id = ddi.inspector_id 
			left join stakeholder_onboarding so on so.stakeholder_onboarding_id::varchar = mu.hr_id 
			where ddi.training_center_id = ?1 and ddi.sanction_order = ?2 and extended_inspection_date < current_date and ddi.inspection_status <>'P' 
						""", nativeQuery = true)
	public List<Object[]> getPreviousInspectionList(int trainingCenterId, String sanctionOrder);

	@Query(value = "select sv.updated_by srlmid, so.name, to_char(sv.updated_on,'DD-MM-YYYY') as duediligencedate, training_center_id  "
			+ "from training_centers tc left join training_center_srlm_verification sv on tc.id = sv.tc_id "
			+ "left join mst_user mu on mu.login_id = sv.updated_by "
			+ "left join stakeholder_onboarding so on so.stakeholder_onboarding_id::varchar = mu.hr_id "
			+ "where tc.id = ?1 and tc.sanction_order = ?2 and tc.tc_status = 'SS'", nativeQuery = true)
	public List<Object[]> getDueDiligenceList(int trainingCenterId, String sanctionOrder);

	@Query(value = """
			select batch_id, batch_reg_no, cr.trade_name from ddugky_batch_registration br 
			left join course_registration cr on cr.id = br.trade_code_id 
			where batch_closer_date < CURRENT_DATE and traning_center_id = ?1 and br.sanction_order = ?2
			""", nativeQuery = true)
	public List<Object[]> getTrainingCenterPreviousBatchList(int trainingCenterId, String sanctionOrder);

	@Query(value = "WITH RandomCandidates AS ( SELECT candidate_id FROM ddugky_batch_candidate_mapping WHERE batch_id = ?1 ORDER BY RANDOM() LIMIT 5),  "
			+ "RankedAttachments AS (SELECT aadhar_image, login_id, updated_on, attachment_id, ROW_NUMBER() OVER (PARTITION BY login_id "
			+ "ORDER BY updated_on DESC) AS rn FROM candidate_attachment WHERE aadhar_image IS NOT NULL), "
			+ "CandidateInspectionStatus as (select candidate_id, batch_id, status from ddugky_previous_batch_candidate_data_inspection) "
			+ "SELECT c.candidate_id AS login_id, c.candidate_name, c.roll_no, c.mobile_no, r.aadhar_image, r.attachment_id, cad.aadhar_state_name, COALESCE(cis.status,0) status  "
			+ "FROM RandomCandidates rc JOIN ddugky_batch_candidate_mapping c  ON c.candidate_id = rc.candidate_id LEFT JOIN RankedAttachments r   "
			+ "ON c.candidate_id = r.login_id AND r.rn = 1 LEFT JOIN mst_candidate_adhaar_details cad ON cad.login_id = c.candidate_id "
			+ "left join CandidateInspectionStatus cis on rc.candidate_id = cis.candidate_id", nativeQuery = true)
	public List<Object[]> getCandiateListForInspection(int batchId);

	@Query(value = "WITH InspectionCandidate AS (select candidate_id, candidate_name, roll_no, mobile_no, state_name, inspection_id "
			+ "from inspection_previous_batch_candidate_details where batch_id= ?1 and org_id = ?2),  "
			+ "RankedAttachments AS (SELECT aadhar_image, login_id, updated_on, attachment_id, ROW_NUMBER() OVER (PARTITION BY login_id  "
			+ "ORDER BY updated_on DESC) AS rn FROM candidate_attachment WHERE aadhar_image IS NOT NULL), "
			+ "CandidateInspectionStatus as (select candidate_id, batch_id, status from ddugky_previous_batch_candidate_data_inspection)  "
			+ "select ic.candidate_id, candidate_name, roll_no, mobile_no, state_name, aadhar_image, attachment_id, COALESCE(cis.status,0) status  "
			+ "from InspectionCandidate ic left join RankedAttachments ra on ic.candidate_id = ra.login_id "
			+ "left join CandidateInspectionStatus cis on ic.candidate_id = cis.candidate_id where ic.inspection_id =?3", nativeQuery = true)
	public List<Object[]> getExistCandiateListForInspection(int batchId, String orgId, int inspectionId);

	@Query(value = "select inspection_id,batch_id,candidate_id,external_assessment, external_assessment_remark,passed_failed,passed_failed_remark,received_certificate, "
			+ "received_certificate_remark,ojt_joined,ojt_joined_remark,ojt_certificate_received,ojt_certificate_received_remark, ojt_entitlement_received,"
			+ "ojt_entitlement_received_remark,entitlement_details,ojt_verification,ojt_verification_remark,performance_evaluation_plan,performance_evaluation_plan_remark, "
			+ "got_offer_letter,got_offer_letter_remark,job_joined,job_joined_remark,salary,salary_remark,match_with_minimum_wages_of_the_state, "
			+ "match_with_minimum_wages_of_the_state_remark,candidate_current_status,candidate_current_status_remark,pss_amount_disbursed_to_the_candidate, "
			+ "pss_amount_disbursed_to_the_candidate_remark,working_month_no,reason_for_not_working,replacement_action_by_pia,status "
			+ "from ddugky_previous_batch_candidate_data_inspection where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and org_id = ?4 ", nativeQuery = true)
	public List<Object[]> getCandiateInspectionDetailsList(int inspectionId, int batchId, String candidateId,
			String orgId);

	@Query(value = """
			select distinct br.batch_id, batch_reg_no, cr.trade_name, traning_center_id, br.sanction_order from ddugky_batch_registration br 
			left join course_registration cr on cr.id = br.trade_code_id 
			right join ddugky_batch_candidate_mapping bm on bm.batch_id = br.batch_id 
			where (CURRENT_DATE between br.batch_start_date and COALESCE(br.batch_closer_date, CURRENT_DATE + 1)) 
			and traning_center_id = ?1 and br.sanction_order = ?2
						""", nativeQuery = true)
	public List<Object[]> getTrainingCenterCurrentBatchList(int trainingCenterId, String sanctionOrder);

	@Query(value = """
			WITH RandomCandidates AS ( SELECT candidate_id FROM ddugky_batch_candidate_mapping WHERE batch_id = ?1 ), 
			RankedAttachments AS (SELECT * FROM (SELECT aadhar_image, login_id, updated_on, attachment_id, ROW_NUMBER() OVER (PARTITION BY login_id 
			ORDER BY updated_on DESC) AS rn FROM candidate_attachment ca left join ddugky_batch_candidate_mapping cm on cm.candidate_id = ca.login_id
			WHERE aadhar_image IS NOT NULL and batch_id= ?1)xy WHERE rn = 1) 
			SELECT c.candidate_id AS login_id, c.candidate_name, c.roll_no, c.mobile_no, r.aadhar_image, r.attachment_id, cad.aadhar_state_name 
			FROM RandomCandidates rc JOIN ddugky_batch_candidate_mapping c  ON c.candidate_id = rc.candidate_id LEFT JOIN RankedAttachments r  
			ON c.candidate_id = r.login_id AND r.rn = 1 LEFT JOIN mst_candidate_adhaar_details cad ON cad.login_id = c.candidate_id ORDER BY RANDOM() LIMIT 5			
			""", nativeQuery = true)
	public List<Object[]> getOngoingBatchCandiateListForInspection(int batchId);

	@Query(value = """
			WITH InspectionCandidate AS (SELECT candidate_id, candidate_name, roll_no, mobile_no, state_name, inspection_id  
			from inspection_ongoing_batch_candidate_details  WHERE batch_id= ?1 and org_id = ?2), 
			RankedAttachments AS (SELECT * FROM (SELECT aadhar_image, login_id, updated_on, attachment_id, ROW_NUMBER() OVER (PARTITION BY login_id 
			ORDER BY updated_on DESC) AS rn FROM candidate_attachment ca left join ddugky_batch_candidate_mapping cm on cm.candidate_id = ca.login_id
			WHERE aadhar_image IS NOT NULL and batch_id= ?1)xy WHERE rn = 1) 
			select ic.candidate_id, candidate_name, roll_no, mobile_no, state_name, aadhar_image, attachment_id 
			from InspectionCandidate ic left join RankedAttachments ra on ic.candidate_id = ra.login_id where ic.inspection_id =?3
			""", nativeQuery = true)
	public List<Object[]> getOngoingBatchExistCandiateListForInspection(int batchId, String orgId, int inspectionId);

	@Query(value = "select exists (select 1 from today_attendance where org_emp_code = ?1 " + "union all "
			+ "select 1 from mst_ddugky_app_attendance where candidate_id = ?1 and attendance_date = ?2)", nativeQuery = true)
	public boolean getCandiateTodayAttendanceStatus(String candidateId, LocalDate localDate, int batchId);

	@Query(value = "select recordstatus, attendancestatus, assessmentstatus, lmaterialtstatus, entitlementsstatus, rfstatus from ( "
			+ "(select COALESCE(SUM(COALESCE(status,0)),0) recordstatus from ddugky_inspection_candidate_record_verification where inspection_id = ?1 and candidate_id =  ?2  and org_id = ?3)aa "
			+ "cross join "
			+ "(select COALESCE(SUM(COALESCE(status,0)),0) attendancestatus from ddugky_batch_candidate_attendance_verification where inspection_id = ?1 and candidate_id =  ?2 and org_id = ?3)bb "
			+ "cross join "
			+ "(select COALESCE(SUM(COALESCE(status,0)),0) assessmentstatus from ddugky_batch_candidate_assessment_verification where inspection_id = ?1 and candidate_id =  ?2 and org_id = ?3)cc "
			+ "cross join "
			+ "(select COALESCE(SUM(COALESCE(status,0)),0) lmaterialtstatus from ddugky_inspection_learning_material_verification where inspection_id = ?1 and candidate_id =  ?2 and org_id = ?3)dd "
			+ "cross join "
			+ "(select COALESCE(SUM(COALESCE(status,0)),0) entitlementsstatus from ddugky_inspection_candidate_entitlements_distribution where inspection_id = ?1 and candidate_id =  ?2 and org_id = ?3)ee "
			+ "cross join "
			+ "(select COALESCE(SUM(COALESCE(status,0)),0) rfstatus from ddugky_inspection_residential_facility_verification where inspection_id = ?1 and candidate_id =  ?2 and org_id = ?3)ff)", nativeQuery = true)
	public List<Object[]> getBatchCandidateInspectionSectionStatusList(int inspectionId, String candidateId,
			String orgId);

	@Query(value = """
						select  distinct on (trainer_code) trainer_code, so.name, mu.login_id, mu.user_design, so.mobile,
			so.name ||' ('|| case when domain_non_domain_code = 'domain' then domain_non_domain_code 
			else column_non_domain_trainer end ||')' as trainerName from ddugky_batch_trainer_detail bt 
			left join ddugky_batch_registration br on bt.batch_id = br.batch_id 
			left join stakeholder_onboarding so on bt.trainer_code = so.stakeholder_onboarding_id 
			left join mst_user mu on mu.hr_id::integer = so.stakeholder_onboarding_id 
			where(CURRENT_DATE between br.batch_start_date and coalesce(br.batch_closer_date, CURRENT_DATE + 1)) 
			and mu.active_flag = 'Y' and traning_center_id = ?1
						""", nativeQuery = true)
	public List<Object[]> getTrainersDetailsForInspectionList(int trainingCenterId);

	@Query(value = "select total_percentage from (select a.batch_id,b.candidate_id,candidate_name,batch_reg_no,batch_start_date,batch_end_date,  "
			+ "(current_date-batch_start_date::date)+1 total_days, " + "count(attendance_date)total_attandance, "
			+ "round((count(attendance_date)::numeric/((current_date-batch_start_date::date)+1)::numeric)*100,2) "
			+ "total_percentage " + "from ddugky_batch_registration a "
			+ "inner join ddugky_batch_candidate_mapping b on a.batch_id=b.batch_id " + "left join  "
			+ "(select attendance_date,candidate_id  from ( "
			+ "select  attendance_date,candidate_id from mst_ddugky_app_attendance  "
			+ "where check_in is not null and check_out is not null and coalesce(candidate_id,'')!='' "
			+ "group by attendance_date,candidate_id " + "union all "
			+ "select in_time::date, org_emp_code from prior_today_attendance  "
			+ "where in_time is not null and out_time is not null and coalesce(org_emp_code,'')!='' "
			+ "group by in_time::date, org_emp_code " + ")a ) c " + "on c.candidate_id=b.candidate_id "
			+ "and attendance_date between batch_start_date and current_date "
			+ "group by a.batch_id,b.candidate_id,candidate_name,batch_reg_no,batch_start_date,batch_end_date) abc where candidate_id = ?1", nativeQuery = true)
	public int getAttendancePercentage(String candidateId);

	@Query(value = """
			WITH pcdi AS (SELECT  t.id, t.inspection_id, t.batch_id, t.candidate_id, v.question_type, v.qid, v.answer, v.remark, t.org_id 
			FROM public.ddugky_previous_batch_candidate_data_inspection t CROSS JOIN LATERAL(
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
			) AS v(question_type, qid, answer, remark) WHERE v.answer = 'No') 
			SELECT 'PreviousBatchDataVerification' sactionName,pcd.candidate_id, pcd.candidate_name, pcd.batch_id, pcd.inspection_id,
			pcdvq.question_id, pcdvq.question, pcdi.remark FROM pcdi 
			JOIN inspection_previous_batch_candidate_details pcd 
			ON pcd.candidate_id = pcdi.candidate_id 
			AND pcd.batch_id = pcdi.batch_id 
			AND pcd.inspection_id = pcdi.inspection_id 
			JOIN inspection_previous_batch_data_verification_question pcdvq 
			ON pcdi.qid = pcdvq.question_id where pcd.inspection_id = ?1
			""", nativeQuery = true)
	public List<Object[]> getPreviousBatchDataVerificationList(int inspectionId);

	@Query(value = """
			select 'DocumentsStandardFormsAvailability' standardFormSaction, sf.inspection_id, sf.question_id, sfq.question, sf.remark 
			from ddugky_inspection_standard_form sf 
			inner join inspection_standard_forms_question sfq on sf.question_id = sfq.question_id 
			where sf.answer = 'No' and inspection_id = ?1
			""", nativeQuery = true)
	public List<Object[]> getDocumentsStandardFormsAvailabilityList(int inspectionId);

	@Query(value = """
			WITH ta AS (SELECT  t.id, t.inspection_id, t.trainer_code, v.question_type, v.qid, v.answer, v.remark, t.org_id 
			FROM public.ddugky_inspection_trainer_attendance t CROSS JOIN LATERAL(
			VALUES('trainer_attendance_match', t.trainer_attendance_match_qid, t.trainer_attendance_match, t.trainer_attendance_match_remark),
			('trainer_counselling_arranged', t.trainer_counselling_arranged_qid, t.trainer_counselling_arranged, t.trainer_counselling_arranged_remark),
			('trainer_entry_exit_aclp', t.trainer_entry_exit_aclp_qid, t.trainer_entry_exit_aclp, t.trainer_entry_exit_aclp_remark),
			('replacement_arrangement', t.replacement_arrangement_qid, t.replacement_arrangement, t.replacement_arrangement_remark) 
			) AS v(question_type, qid, answer, remark) WHERE v.answer = 'No') 
			SELECT 'ValidateTrainerAttendance' ValidateTrainerAttendance, ta.inspection_id, ta.trainer_code,taq.question_id, taq.question, ta.remark, so.name 
			FROM ta JOIN inspection_trainer_attendance_questions taq 
			ON ta.qid = taq.question_id left join stakeholder_onboarding so on ta.trainer_code = so.stakeholder_onboarding_id 
			where ta.inspection_id= ?1 
			""", nativeQuery = true)
	public List<Object[]> getValidateTrainerAttendanceList(int inspectionId);

	@Query(value = """
			WITH tco AS (SELECT t.id, t.inspection_id, t.trainer_code, v.qid, v.answer, v.remark, t.org_id 
			FROM public.ddugky_inspection_trainer_class_observation t CROSS JOIN LATERAL (
			VALUES('answers_queries_clearly', t.answers_queries_clearly_qid, t.answers_queries_clearly, t.answers_queries_clearly_remark),
			('encourages_candidate_questions', t.encourages_candidate_questions_qid, t.encourages_candidate_questions, t.encourages_candidate_questions_remark),
			('evaluates_performance_feedback', t.evaluates_performance_feedback_qid, t.evaluates_performance_feedback, t.evaluates_performance_feedback_remark),
			('guides_job_readiness', t.guides_job_readiness_qid, t.guides_job_readiness, t.guides_job_readiness_remark),
			('internal_assessment_on_schedule', t.internal_assessment_on_schedule_qid, t.internal_assessment_on_schedule, t.internal_assessment_on_schedule_remark),
			('maintains_class_discipline', t.maintains_class_discipline_qid, t.maintains_class_discipline, t.maintains_class_discipline_remark),
			('session_as_per_lesson_plan', t.session_as_per_lesson_plan_qid, t.session_as_per_lesson_plan, t.session_as_per_lesson_plan_remark),
			('session_interactive', t.session_interactive_qid, t.session_interactive, t.session_interactive_remark),
			('trainer_addressing_candidates', t.trainer_addressing_candidates_qid, t.trainer_addressing_candidates, t.trainer_addressing_candidates_remark),
			('trainer_confident_communication', t.trainer_confident_communication_qid, t.trainer_confident_communication, t.trainer_confident_communication_remark),
			('trainer_facing_class', t.trainer_facing_class_qid, t.trainer_facing_class, t.trainer_facing_class_remark),
			('trainer_without_material_ref', t.trainer_without_material_ref_qid, t.trainer_without_material_ref, t.trainer_without_material_ref_remark),
			('uses_audiovisual_aids', t.uses_audiovisual_aids_qid, t.uses_audiovisual_aids, t.uses_audiovisual_aids_remark),
			('uses_examples_methods', t.uses_examples_methods_qid, t.uses_examples_methods, t.uses_examples_methods_remark)
			) AS v(question_type, qid, answer, remark) WHERE v.answer = 'No') 
			SELECT 'TrainingQuality' trainingQualitySection, tco.inspection_id, tco.trainer_code, tcoq.question_id,  tcoq.question,  tco.remark 
			FROM tco JOIN inspection_trainer_class_observation_questions tcoq ON tco.qid = tcoq.question_id 
			where inspection_id = ?1 
			""", nativeQuery = true)
	public List<Object[]> getTrainingQualityList(int inspectionId);

	@Query(value = """
						WITH ocvs1 AS (
			    SELECT 
					'CandidateRecordVerification' sectionName,
			        t.id,
			        t.inspection_id,
			        t.batch_id,
			        t.candidate_id,
			        v.question_type,
			        v.qid,
			        v.answer,
			        v.remark,
					t.org_id 
			    FROM public.ddugky_inspection_candidate_record_verification t 
			    CROSS JOIN LATERAL (
			        VALUES
			            ('category_proof',  t.category_proof_qid,  t.category_proof,  t.category_proof_remark),
			            ('education_proof', t.education_proof_qid, t.education_proof, t.education_proof_remark),
			            ('minority_proof',  t.minority_proof_qid,  t.minority_proof,  t.minority_proof_remark),
			            ('poverty_proof',   t.poverty_proof_qid,   t.poverty_proof,   t.poverty_proof_remark),
			            ('pwd_proof',       t.pwd_proof_qid,       t.pwd_proof,       t.pwd_proof_remark)
			    ) AS v(question_type, qid, answer, remark) 
			    WHERE v.answer = 'No'
			), 

			ocvs2 AS (
			    SELECT 
					'CandidateAssessmentVerification' sectionName,
			        t.id,
			        t.inspection_id,
			        t.batch_id,
			        t.candidate_id,
			        v.question_type,
			        v.qid,
			        v.answer,
			        v.remark,
					t.org_id 
			    FROM public.ddugky_batch_candidate_assessment_verification t 
			    CROSS JOIN LATERAL (
			        VALUES
			            (
			                'actual_and_revaluation_marks_difference',
			                t.actual_and_revaluation_marks_difference_qid,
			                t.actual_and_revaluation_marks_difference,
			                t.actual_and_revaluation_marks_difference_remark
			            ),
			            (
			                'camera_verified',
			                t.camera_verified_qid,
			                t.camera_verified,
			                t.camera_verified_remark
			            ),
			            (
			                'malpractices_observed',
			                t.malpractices_observed_qid,
			                t.malpractices_observed,
			                t.malpractices_observed_remark
			            ),
			            (
			                'present_assessment',
			                t.present_assessment_qid,
			                t.present_assessment,
			                t.present_assessment_remark
			            ),
			            (
			                'retest_marks_difference',
			                t.retest_marks_difference_qid,
			                t.retest_marks_difference,
			                t.retest_marks_difference_remark
			            ),
			            (
			                'seriousness',
			                t.seriousness_qid,
			                t.seriousness,
			                t.seriousness_remark
			            )
			    ) AS v(question_type, qid, answer, remark) 
			    WHERE v.answer = 'No'
			), 

			ocvs3 AS (
			    SELECT 
					'CandidateAttendanceVerification' sectionName,
			        t.id,
			        t.inspection_id,
			        t.batch_id,
			        t.candidate_id,
			        v.question_type,
			        v.qid,
			        v.answer,
			        v.remark,
					t.org_id 
			    FROM public.ddugky_batch_candidate_attendance_verification t 
			    CROSS JOIN LATERAL (
			        VALUES
			            (
			                'attendance_counselling',
			                t.attendance_counselling_qid,
			                t.attendance_counselling,
			                t.attendance_counselling_remark
			            ),
			            (
			                'biomatric_attendance',
			                t.biomatric_attendance_qid,
			                t.biomatric_attendance,
			                t.biomatric_attendance_remark
			            ),
			            (
			                'regularly_attend',
			                t.regularly_attend_qid,
			                t.regularly_attend,
			                t.regularly_attend_remark
			            )
			    ) AS v(question_type, qid, answer, remark) 
			    WHERE v.answer = 'No'
			),

			ocvs4 AS (
			    SELECT 
			    'ResidentialFacilityVerification' sectionName,
			    t.id,
			    t.inspection_id,
			    t.batch_id,
			    t.candidate_id,
			    v.question_type,
			    v.qid,
			    v.answer,
			    v.remark,
				t.org_id 
			FROM public.ddugky_inspection_residential_facility_verification t 
			CROSS JOIN LATERAL (
			    VALUES
			        (
			            'basic_information_board',
			            t.basic_information_board_qid,
			            t.basic_information_board,
			            t.basic_information_board_remark
			        ),
			        (
			            'biometric_attendance',
			            t.biometric_attendance_qid,
			            t.biometric_attendance,
			            t.biometric_attendance_remark
			        ),
			        (
			            'contact_details_board',
			            t.contact_details_board_qid,
			            t.contact_details_board,
			            t.contact_details_board_remark
			        ),
			        (
			            'dining_recreation_space',
			            t.dining_recreation_space_qid,
			            t.dining_recreation_space,
			            t.dining_recreation_space_remark
			        ),
			        (
			            'doctor_on_call',
			            t.doctor_on_call_qid,
			            t.doctor_on_call,
			            t.doctor_on_call_remark
			        ),
			        (
			            'drinking_water_available',
			            t.drinking_water_available_qid,
			            t.drinking_water_available,
			            t.drinking_water_available_remark
			        ),
			        (
			            'entitlement_responsibilities_board',
			            t.entitlement_responsibilities_board_qid,
			            t.entitlement_responsibilities_board,
			            t.entitlement_responsibilities_board_remark
			        ),
			        (
			            'first_aid_kit',
			            t.first_aid_kit_qid,
			            t.first_aid_kit,
			            t.first_aid_kit_remark
			        ),
			        (
			            'food_as_per_menu',
			            t.food_as_per_menu_qid,
			            t.food_as_per_menu,
			            t.food_as_per_menu_remark
			        ),
			        (
			            'food_committee_formed',
			            t.food_committee_formed_qid,
			            t.food_committee_formed,
			            t.food_committee_formed_remark
			        ),
			        (
			            'food_quality_hygiene',
			            t.food_quality_hygiene_qid,
			            t.food_quality_hygiene,
			            t.food_quality_hygiene_remark
			        ),
			        (
			            'genset_power_cut',
			            t.genset_power_cut_qid,
			            t.genset_power_cut,
			            t.genset_power_cut_remark
			        ),
			        (
			            'grievance_register',
			            t.grievance_register_qid,
			            t.grievance_register,
			            t.grievance_register_remark
			        ),
			        (
			            'grievance_register_accessible',
			            t.grievance_register_accessible_qid,
			            t.grievance_register_accessible,
			            t.grievance_register_accessible_remark
			        ),
			        (
			            'grievances_addressed_properly',
			            t.grievances_addressed_properly_qid,
			            t.grievances_addressed_properly,
			            t.grievances_addressed_properly_remark
			        ),
			        (
			            'hostel_hygienic_conditions',
			            t.hostel_hygienic_conditions_qid,
			            t.hostel_hygienic_conditions,
			            t.hostel_hygienic_conditions_remark
			        ),
			        (
			            'hostel_name_board_available',
			            t.hostel_name_board_available_qid,
			            t.hostel_name_board_available,
			            t.hostel_name_board_available_remark
			        ),
			        (
			            'individual_bed',
			            t.individual_bed_qid,
			            t.individual_bed,
			            t.individual_bed_remark
			        ),
			        (
			            'indoor_games_equipment',
			            t.indoor_games_equipment_qid,
			            t.indoor_games_equipment,
			            t.indoor_games_equipment_remark
			        ),
			        (
			            'kitchen_dining_hygienic',
			            t.kitchen_dining_hygienic_qid,
			            t.kitchen_dining_hygienic,
			            t.kitchen_dining_hygienic_remark
			        ),
			        (
			            'number_of_washbasins',
			            t.number_of_washbasins_qid,
			            t.number_of_washbasins,
			            t.number_of_washbasins_remark
			        ),
			        (
			            'overhead_tank_cleaned',
			            t.overhead_tank_cleaned_qid,
			            t.overhead_tank_cleaned,
			            t.overhead_tank_cleaned_remark
			        ),
			        (
			            'pickup_drop_facility',
			            t.pickup_drop_facility_qid,
			            t.pickup_drop_facility,
			            t.pickup_drop_facility_remark
			        ),
			        (
			            'quarterly_health_checkup',
			            t.quarterly_health_checkup_qid,
			            t.quarterly_health_checkup,
			            t.quarterly_health_checkup_remark
			        ),
			        (
			            'security_warden_present',
			            t.security_warden_present_qid,
			            t.security_warden_present,
			            t.security_warden_present_remark
			        ),
			        (
			            'separate_hostels',
			            t.separate_hostels_qid,
			            t.separate_hostels,
			            t.separate_hostels_remark
			        ),
			        (
			            'toilet_hygiene_maintained',
			            t.toilet_hygiene_maintained_qid,
			            t.toilet_hygiene_maintained,
			            t.toilet_hygiene_maintained_remark
			        ),
			        (
			            'toilet_signage',
			            t.toilet_signage_qid,
			            t.toilet_signage,
			            t.toilet_signage_remark
			        ),
			        (
			            'tv_cable_available',
			            t.tv_cable_available_qid,
			            t.tv_cable_available,
			            t.tv_cable_available_remark
			        ),
			        (
			            'warden_police_verification',
			            t.warden_police_verification_qid,
			            t.warden_police_verification,
			            t.warden_police_verification_remark
			        )
			) AS v(question_type, qid, answer, remark) 
				WHERE v.answer = 'No'
			),

			ocvs5 AS (
			    SELECT 
					'LearningMaterialVerification' sectionName,
			        t.id,
			        t.inspection_id,
			        t.batch_id,
			        t.candidate_id,
			        v.question_type,
			        v.qid,
			        v.answer,
			        v.remark,
					t.org_id 
			    FROM public.ddugky_inspection_learning_material_verification t 
			    CROSS JOIN LATERAL (
			        VALUES
			            ('bilingual_id_card', t.bilingual_id_card_qid, t.bilingual_id_card, t.bilingual_id_card_remark),
			            ('bilingual_tlm_english_skills', t.bilingual_tlm_english_skills_qid, t.bilingual_tlm_english_skills, t.bilingual_tlm_english_skills_remark),
			            ('bilingual_tlm_it_skills', t.bilingual_tlm_it_skills_qid, t.bilingual_tlm_it_skills, t.bilingual_tlm_it_skills_remark),
			            ('bilingual_tlm_soft_skills', t.bilingual_tlm_soft_skills_qid, t.bilingual_tlm_soft_skills, t.bilingual_tlm_soft_skills_remark),
			            ('domain_curriculum', t.domain_curriculum_qid, t.domain_curriculum, t.domain_curriculum_remark),
			            ('ip_enabled_camera_footage_assessments', t.ip_enabled_camera_footage_assessments_qid, t.ip_enabled_camera_footage_assessments, t.ip_enabled_camera_footage_assessments_remark),
			            ('practical_learning_provided', t.practical_learning_provided_qid, t.practical_learning_provided, t.practical_learning_provided_remark),
			            ('tablets_uploaded', t.tablets_uploaded_qid, t.tablets_uploaded, t.tablets_uploaded_remark),
			            ('training_kit', t.training_kit_qid, t.training_kit, t.training_kit_remark),
			            ('usage_lab_equipment', t.usage_lab_equipment_qid, t.usage_lab_equipment, t.usage_lab_equipment_remark)
			    ) AS v(question_type, qid, answer, remark) 
			    WHERE v.answer = 'No'
			),

			ocvs6 AS (
			    SELECT 
					'CandidateEntitlementsDistribution' sectionName,
			        t.id,
			        t.inspection_id,
			        t.batch_id,
			        t.candidate_id,
			        v.question_type,
			        v.qid,
			        v.answer,
			        v.remark,
					t.org_id 
			    FROM public.ddugky_inspection_candidate_entitlements_distribution t 
			    CROSS JOIN LATERAL (
			        VALUES
			            ('bank_account_opened', t.bank_account_opened_qid, t.bank_account_opened, t.bank_account_opened_remark),
			            ('entitlements_paid', t.entitlements_paid_qid, t.entitlements_paid, t.entitlements_paid_remark),
			            ('insurance_benefits_provided', t.insurance_benefits_provided_qid, t.insurance_benefits_provided, t.insurance_benefits_provided_remark),
			            ('medicine_provided', t.medicine_provided_qid, t.medicine_provided, t.medicine_provided_remark),
			            ('pads_masks_provided', t.pads_masks_provided_qid, t.pads_masks_provided, t.pads_masks_provided_remark),
			            ('received_free_training_material', t.received_free_training_material_qid, t.received_free_training_material, t.received_free_training_material_remark),
			            ('to_fro_entitlement_paid', t.to_fro_entitlement_paid_qid, t.to_fro_entitlement_paid, t.to_fro_entitlement_paid_remark),
			            ('training_free', t.training_free_qid, t.training_free, t.training_free_remark),
			            ('uniform_provided_infirst_month', t.uniform_provided_infirst_month_qid, t.uniform_provided_infirst_month, t.uniform_provided_infirst_month_remark)
			    ) AS v(question_type, qid, answer, remark) 
			    WHERE v.answer = 'No'
			)

			SELECT 
			    'OngoingBatchCandidateVerification' AS sectionType,
				ocvs1.sectionName,
			    ocd.candidate_id,
			    ocd.candidate_name,
			    ocd.batch_id,
			    ocd.inspection_id,
			    q.question_id,
			    q.question,
			    ocvs1.remark 
			FROM ocvs1 
			JOIN inspection_ongoing_batch_candidate_details ocd 
			      ON ocd.candidate_id = ocvs1.candidate_id 
			     AND ocd.batch_id = ocvs1.batch_id 
			     AND ocd.inspection_id = ocvs1.inspection_id 
			JOIN document_verification_questions q 
			      ON ocvs1.qid = q.question_id 
				where ocvs1.inspection_id = ?1  

			UNION ALL 

			SELECT 
			    'OngoingBatchCandidateVerification' AS sectionType,
				ocvs2.sectionName,
			    ocd.candidate_id,
			    ocd.candidate_name,
			    ocd.batch_id,
			    ocd.inspection_id,
			    q.question_id,
			    q.question,
			    ocvs2.remark 
			FROM ocvs2 
			JOIN inspection_ongoing_batch_candidate_details ocd 
			      ON ocd.candidate_id = ocvs2.candidate_id 
			     AND ocd.batch_id = ocvs2.batch_id 
			     AND ocd.inspection_id = ocvs2.inspection_id 
			JOIN inspection_candidate_assessment_process_questions q 
			      ON ocvs2.qid = q.question_id 
				where ocvs2.inspection_id = ?1  

			UNION ALL 

			SELECT 
			    'OngoingBatchCandidateVerification' AS sectionType,
				ocvs3.sectionName,
			    ocd.candidate_id,
			    ocd.candidate_name,
			    ocd.batch_id,
			    ocd.inspection_id,
			    q.question_id,
			    q.question,
			    ocvs3.remark 
			FROM ocvs3 
			JOIN inspection_ongoing_batch_candidate_details ocd 
			      ON ocd.candidate_id = ocvs3.candidate_id 
			     AND ocd.batch_id = ocvs3.batch_id 
			     AND ocd.inspection_id = ocvs3.inspection_id 
			JOIN inspection_candidate_attendance_questions q 
			      ON ocvs3.qid = q.question_id 
				where ocvs3.inspection_id = ?1  

			UNION ALL 

			SELECT 
			    'OngoingBatchCandidateVerification' AS sectionType,
				ocvs4.sectionName,
			    ocd.candidate_id,
			    ocd.candidate_name,
			    ocd.batch_id,
			    ocd.inspection_id,
			    q.question_id,
			    q.question,
			    ocvs4.remark 
			FROM ocvs4 
			JOIN inspection_ongoing_batch_candidate_details ocd 
			      ON ocd.candidate_id = ocvs4.candidate_id 
			     AND ocd.batch_id = ocvs4.batch_id 
			     AND ocd.inspection_id = ocvs4.inspection_id 
			JOIN inspection_residential_facility_questions q 
			      ON ocvs4.qid = q.question_id 
				where ocvs4.inspection_id = ?1  

			UNION ALL 

			SELECT 
			    'OngoingBatchCandidateVerification' AS sectionType,
				ocvs5.sectionName,
			    ocd.candidate_id,
			    ocd.candidate_name,
			    ocd.batch_id,
			    ocd.inspection_id,
			    q.question_id,
			    q.question,
			    ocvs5.remark 
			FROM ocvs5 
			JOIN inspection_ongoing_batch_candidate_details ocd 
			      ON ocd.candidate_id = ocvs5.candidate_id 
			     AND ocd.batch_id = ocvs5.batch_id 
			     AND ocd.inspection_id = ocvs5.inspection_id 
			JOIN ddugky_inspection_learning_material_verification_questions q 
			      ON ocvs5.qid = q.question_id 
				where ocvs5.inspection_id = ?1  

			UNION ALL 

			SELECT 
			    'OngoingBatchCandidateVerification' AS sectionType,
				ocvs6.sectionName,
			    ocd.candidate_id,
			    ocd.candidate_name,
			    ocd.batch_id,
			    ocd.inspection_id,
			    q.question_id,
			    q.question,
			    ocvs6.remark 
			FROM ocvs6 
			JOIN inspection_ongoing_batch_candidate_details ocd 
			      ON ocd.candidate_id = ocvs6.candidate_id 
			     AND ocd.batch_id = ocvs6.batch_id 
			     AND ocd.inspection_id = ocvs6.inspection_id 
			JOIN inspection_candidate_entitlements_distribution_questions q 
			      ON ocvs6.qid = q.question_id 
			where ocvs6.inspection_id = ?1  
						""", nativeQuery = true)
	public List<Object[]> getOngoingBatchCandidateList(int inspectionId);

	@Query(value = """
			WITH RandomCandidates AS ( SELECT candidate_id FROM ddugky_batch_candidate_mapping WHERE batch_id = ?1),
			RankedAttachments AS (SELECT * FROM (SELECT aadhar_image, login_id, updated_on, attachment_id, ROW_NUMBER() OVER (PARTITION BY login_id 
			ORDER BY updated_on DESC) AS rn FROM candidate_attachment ca left join ddugky_batch_candidate_mapping cm on cm.candidate_id = ca.login_id
			WHERE aadhar_image IS NOT NULL and batch_id= ?1)xy WHERE rn = 1) 
			SELECT DISTINCT ON (c.candidate_id) c.candidate_id AS login_id, c.candidate_name, c.roll_no, c.mobile_no, r.aadhar_image, r.attachment_id, cad.aadhar_state_name 
			FROM RandomCandidates rc JOIN ddugky_batch_candidate_mapping c  ON c.candidate_id = rc.candidate_id LEFT JOIN RankedAttachments r 
			ON c.candidate_id = r.login_id AND r.rn = 1 LEFT JOIN mst_candidate_adhaar_details cad ON cad.login_id = c.candidate_id 
			left join today_attendance  ta on ta.org_emp_code= rc.candidate_id left join mst_ddugky_app_attendance aa on 
			aa.candidate_id=rc.candidate_id 
			where current_date=case when DATE(in_time) is not null then DATE(in_time)::date else attendance_date::date end ORDER BY c.candidate_id, RANDOM() LIMIT 5; 
						""", nativeQuery = true)
	public List<Object[]> getPresentCandidateList(int batchId);

}
