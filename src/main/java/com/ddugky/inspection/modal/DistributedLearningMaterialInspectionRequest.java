package com.ddugky.inspection.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistributedLearningMaterialInspectionRequest {
	private String appVersion;
	private int inspectionId;
	private int batchId;
	private String candidateId;
	private int domainCurriculumQid;
	private String domainCurriculum;
	private String domainCurriculumRemark;
	private String domainCurriculumPiaRemark;
	private String domainCurriculumAttachment;
	private int bilingualTlmItSkillsQid;
	private String bilingualTlmItSkills;
	private String bilingualTlmItSkillsRemark;
	private String bilingualTlmItSkillsPiaRemark;
	private String bilingualTlmItSkillsAttachment;
	private int bilingualTlmSoftSkillsQid;
	private String bilingualTlmSoftSkills;
	private String bilingualTlmSoftSkillsRemark;
	private String bilingualTlmSoftSkillsPiaRemark;
	private String bilingualTlmSoftSkillsAttachment;
	private int bilingualTlmEnglishSkillsQid;
	private String bilingualTlmEnglishSkills;
	private String bilingualTlmEnglishSkillsRemark;
	private String bilingualTlmEnglishSkillsPiaRemark;
	private String bilingualTlmEnglishSkillsAttachment;
	private int trainingKitQid;
	private String trainingKit;
	private String trainingKitRemark;
	private String trainingKitPiaRemark;
	private String trainingKitAttachment;
	private int bilingualIDCardQid;
	private String bilingualIDCard;
	private String bilingualIDCardRemark;
	private String bilingualIDCardPiaRemark;
	private String bilingualIDCardAttachment;
	private int practicalLearningProvidedQid;
	private String practicalLearningProvided;
	private String practicalLearningProvidedRemark;
	private String practicalLearningProvidedPiaRemark;
	private String practicalLearningProvidedAttachment;
	private int usageLabEquipmentQid;
	private String usageLabEquipment;
	private String usageLabEquipmentRemark;
	private String usageLabEquipmentPiaRemark;
	private String usageLabEquipmentAttachment;
	private int tabletsUploadedQid;
	private String tabletsUploaded;
	private String tabletsUploadedRemark;
	private String tabletsUploadedPiaRemark;
	private String tabletsUploadedAttachment;
	private int ipEnabledCameraFootageAssessmentsQid;
	private String ipEnabledCameraFootageAssessments;
	private String ipEnabledCameraFootageAssessmentsRemark;
	private String ipEnabledCameraFootageAssessmentsPiaRemark;
	private String ipEnabledCameraFootageAssessmentsAttachment;

}
