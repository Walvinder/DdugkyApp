package com.ddugky.inspection.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ddugky_inspection_trainer_class_observation")
public class TrainerClassObservationInspection {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name = "inspection_id")
	private int inspectionId;

	@Column(name="trainer_code")
	private int trainerCode;

	@Column(name = "trainer_facing_class_qid")
	private int trainerFacingClassQid;

	@Column(name = "trainer_facing_class")
	private String trainerFacingClass;

	@Column(name = "trainer_facing_class_remark")
	private String trainerFacingClassRemark;

	@Column(name = "trainer_facing_class_pia_remark")
	private String trainerFacingClassPiaRemark;

	@Column(name = "trainer_addressing_candidates_qid")
	private int trainerAddressingCandidatesQid;

	@Column(name = "trainer_addressing_candidates")
	private String trainerAddressingCandidates;

	@Column(name = "trainer_addressing_candidates_remark")
	private String trainerAddressingCandidatesRemark;

	@Column(name = "trainer_addressing_candidates_pia_remark")
	private String trainerAddressingCandidatesPiaRemark;

	@Column(name = "session_as_per_lesson_plan_qid")
	private int sessionAsPerLessonPlanQid;

	@Column(name = "session_as_per_lesson_plan")
	private String sessionAsPerLessonPlan;

	@Column(name = "session_as_per_lesson_plan_remark")
	private String sessionAsPerLessonPlanRemark;

	@Column(name = "session_as_per_lesson_plan_pia_remark")
	private String sessionAsPerLessonPlanPiaRemark;

	@Column(name = "maintains_class_discipline_qid")
	private int maintainsClassDisciplineQid;

	@Column(name = "maintains_class_discipline")
	private String maintainsClassDiscipline;

	@Column(name = "maintains_class_discipline_remark")
	private String maintainsClassDisciplineRemark;

	@Column(name = "maintains_class_discipline_pia_remark")
	private String maintainsClassDisciplinePiaRemark;

	@Column(name = "trainer_confident_communication_qid")
	private int trainerConfidentCommunicationQid;

	@Column(name = "trainer_confident_communication")
	private String trainerConfidentCommunication;

	@Column(name = "trainer_confident_communication_remark")
	private String trainerConfidentCommunicationRemark;

	@Column(name = "trainer_confident_communication_pia_remark")
	private String trainerConfidentCommunicationPiaRemark;

	@Column(name = "trainer_without_material_ref_qid")
	private int trainerWithoutMaterialRefQid;

	@Column(name = "trainer_without_material_ref")
	private String trainerWithoutMaterialRef;

	@Column(name = "trainer_without_material_ref_remark")
	private String trainerWithoutMaterialRefRemark;

	@Column(name = "trainer_without_material_ref_pia_remark")
	private String trainerWithoutMaterialRefPiaRemark;

	@Column(name = "uses_audiovisual_aids_qid")
	private int usesAudiovisualAidsQid;

	@Column(name = "uses_audiovisual_aids")
	private String usesAudiovisualAids;

	@Column(name = "uses_audiovisual_aids_remark")
	private String usesAudiovisualAidsRemark;

	@Column(name = "uses_audiovisual_aids_pia_remark")
	private String usesAudiovisualAidsPiaRemark;

	@Column(name = "session_interactive_qid")
	private int sessionInteractiveQid;

	@Column(name = "session_interactive")
	private String sessionInteractive;

	@Column(name = "session_interactive_remark")
	private String sessionInteractiveRemark;

	@Column(name = "session_interactive_pia_remark")
	private String sessionInteractivePiaRemark;

	@Column(name = "encourages_candidate_questions_qid")
	private int encouragesCandidateQuestionsQid;

	@Column(name = "encourages_candidate_questions")
	private String encouragesCandidateQuestions;

	@Column(name = "encourages_candidate_questions_remark")
	private String encouragesCandidateQuestionsRemark;

	@Column(name = "encourages_candidate_questions_pia_remark")
	private String encouragesCandidateQuestionsPiaRemark;

	@Column(name = "answers_queries_clearly_qid")
	private int answersQueriesClearlyQid;

	@Column(name = "answers_queries_clearly")
	private String answersQueriesClearly;

	@Column(name = "answers_queries_clearly_remark")
	private String answersQueriesClearlyRemark;

	@Column(name = "answers_queries_clearly_pia_remark")
	private String answersQueriesClearlyPiaRemark;

	@Column(name = "uses_examples_methods_qid")
	private int usesExamplesMethodsQid;

	@Column(name = "uses_examples_methods")
	private String usesExamplesMethods;

	@Column(name = "uses_examples_methods_remark")
	private String usesExamplesMethodsRemark;

	@Column(name = "uses_examples_methods_pia_remark")
	private String usesExamplesMethodsPiaRemark;

	@Column(name = "internal_assessment_on_schedule_qid")
	private int internalAssessmentOnScheduleQid;

	@Column(name = "internal_assessment_on_schedule")
	private String internalAssessmentOnSchedule;

	@Column(name = "internal_assessment_on_schedule_remark")
	private String internalAssessmentOnScheduleRemark;

	@Column(name = "internal_assessment_on_schedule_pia_remark")
	private String internalAssessmentOnSchedulePiaRemark;

	@Column(name = "evaluates_performance_feedback_qid")
	private int evaluatesPerformanceFeedbackQid;

	@Column(name = "evaluates_performance_feedback")
	private String evaluatesPerformanceFeedback;

	@Column(name = "evaluates_performance_feedback_remark")
	private String evaluatesPerformanceFeedbackRemark;

	@Column(name = "evaluates_performance_feedback_pia_remark")
	private String evaluatesPerformanceFeedbackPiaRemark;

	@Column(name = "guides_job_readiness_qid")
	private int guidesJobReadinessQid;

	@Column(name = "guides_job_readiness")
	private String guidesJobReadiness;

	@Column(name = "guides_job_readiness_remark")
	private String guidesJobReadinessRemark;

	@Column(name = "guides_job_readiness_pia_remark")
	private String guidesJobReadinessPiaRemark;

	@Column(name = "level_cd")
	private String levelCd;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;

	@Column(name = "created_on")
	private Timestamp createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Timestamp updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;

	@Column(name = "status")
	private int status;

}
