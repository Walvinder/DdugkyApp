package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.TrainerClassObservationLog;

public interface TrainerClassObservationLogRepository extends JpaRepository<TrainerClassObservationLog, Long> {

	@Query(value = """
			SELECT t.id, t.inspection_id, t.trainer_code, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_inspection_trainer_class_observation t CROSS JOIN LATERAL (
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
			) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getTrainerClassObservationList(int inspectionId);

	@Query(value = """
			select * from ddugky_inspection_trainer_class_observation_log where inspection_id = ?1 and trainer_code = ?2 and question_id = ?3
			""", nativeQuery = true)
	TrainerClassObservationLog getInstanceByIds(int inspectionId, int trainerCode, int questionId);

}
