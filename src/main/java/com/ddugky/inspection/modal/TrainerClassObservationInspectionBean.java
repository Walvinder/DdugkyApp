
package com.ddugky.inspection.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainerClassObservationInspectionBean {
	private String appVersion;
	private int inspectionId;
	private String subject;
	private int trainerCode;

	private int trainerFacingClassQid;
	private String trainerFacingClass;
	private String trainerFacingClassRemark;
	private String trainerFacingClassPiaRemark;

	private int trainerAddressingCandidatesQid;
	private String trainerAddressingCandidates;
	private String trainerAddressingCandidatesRemark;
	private String trainerAddressingCandidatesPiaRemark;

	private int sessionAsPerLessonPlanQid;
	private String sessionAsPerLessonPlan;
	private String sessionAsPerLessonPlanRemark;
	private String sessionAsPerLessonPlanPiaRemark;

	private int maintainsClassDisciplineQid;
	private String maintainsClassDiscipline;
	private String maintainsClassDisciplineRemark;
	private String maintainsClassDisciplinePiaRemark;

	private int trainerConfidentCommunicationQid;
	private String trainerConfidentCommunication;
	private String trainerConfidentCommunicationRemark;
	private String trainerConfidentCommunicationPiaRemark;

	private int trainerWithoutMaterialRefQid;
	private String trainerWithoutMaterialRef;
	private String trainerWithoutMaterialRefRemark;
	private String trainerWithoutMaterialRefPiaRemark;

	private int usesAudiovisualAidsQid;
	private String usesAudiovisualAids;
	private String usesAudiovisualAidsRemark;
	private String usesAudiovisualAidsPiaRemark;

	private int sessionInteractiveQid;
	private String sessionInteractive;
	private String sessionInteractiveRemark;
	private String sessionInteractivePiaRemark;

	private int encouragesCandidateQuestionsQid;
	private String encouragesCandidateQuestions;
	private String encouragesCandidateQuestionsRemark;
	private String encouragesCandidateQuestionsPiaRemark;

	private int answersQueriesClearlyQid;
	private String answersQueriesClearly;
	private String answersQueriesClearlyRemark;
	private String answersQueriesClearlyPiaRemark;

	private int usesExamplesMethodsQid;
	private String usesExamplesMethods;
	private String usesExamplesMethodsRemark;
	private String usesExamplesMethodsPiaRemark;

	private int internalAssessmentOnScheduleQid;
	private String internalAssessmentOnSchedule;
	private String internalAssessmentOnScheduleRemark;
	private String internalAssessmentOnSchedulePiaRemark;

	private int evaluatesPerformanceFeedbackQid;
	private String evaluatesPerformanceFeedback;
	private String evaluatesPerformanceFeedbackRemark;
	private String evaluatesPerformanceFeedbackPiaRemark;

	private int guidesJobReadinessQid;
	private String guidesJobReadiness;
	private String guidesJobReadinessRemark;
	private String guidesJobReadinessPiaRemark;

}
