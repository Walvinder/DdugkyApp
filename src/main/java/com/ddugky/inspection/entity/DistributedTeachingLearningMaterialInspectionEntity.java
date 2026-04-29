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
@Table(name = "ddugky_inspection_learning_material_verification")
public class DistributedTeachingLearningMaterialInspectionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private long id;

	@Column(name = "inspection_id")
	private int inspectionId;

	@Column(name = "batch_id")
	private int batchId;

	@Column(name = "candidate_id")
	private String candidateId;

	@Column(name = "domain_curriculum_qid")
	private int domainCurriculumQid;

	@Column(name = "domain_curriculum")
	private String domainCurriculum;

	@Column(name = "domain_curriculum_remark")
	private String domainCurriculumRemark;

	@Column(name = "domain_curriculum_pia_remark")
	private String domainCurriculumPiaRemark;

	@Column(name = "domain_curriculum_attachment")
	private String domainCurriculumAttachment;

	@Column(name = "bilingual_tlm_it_skills_qid")
	private int bilingualTlmItSkillsQid;

	@Column(name = "bilingual_tlm_it_skills")
	private String bilingualTlmItSkills;

	@Column(name = "bilingual_tlm_it_skills_remark")
	private String bilingualTlmItSkillsRemark;

	@Column(name = "bilingual_tlm_it_skills_pia_remark")
	private String bilingualTlmItSkillsPiaRemark;

	@Column(name = "bilingual_tlm_it_skills_attachment")
	private String bilingualTlmItSkillsAttachment;

	@Column(name = "bilingual_tlm_soft_skills_qid")
	private int bilingualTlmSoftSkillsQid;

	@Column(name = "bilingual_tlm_soft_skills")
	private String bilingualTlmSoftSkills;

	@Column(name = "bilingual_tlm_soft_skills_remark")
	private String bilingualTlmSoftSkillsRemark;

	@Column(name = "bilingual_tlm_soft_skills_pia_remark")
	private String bilingualTlmSoftSkillsPiaRemark;

	@Column(name = "bilingual_tlm_soft_skills_attachment")
	private String bilingualTlmSoftSkillsAttachment;

	@Column(name = "bilingual_tlm_english_skills_qid")
	private int bilingualTlmEnglishSkillsQid;

	@Column(name = "bilingual_tlm_english_skills")
	private String bilingualTlmEnglishSkills;

	@Column(name = "bilingual_tlm_english_skills_remark")
	private String bilingualTlmEnglishSkillsRemark;

	@Column(name = "bilingual_tlm_english_skills_pia_remark")
	private String bilingualTlmEnglishSkillsPiaRemark;

	@Column(name = "bilingual_tlm_english_skills_attachment")
	private String bilingualTlmEnglishSkillsAttachment;

	@Column(name = "training_kit_qid")
	private int trainingKitQid;

	@Column(name = "training_kit")
	private String trainingKit;

	@Column(name = "training_kit_remark")
	private String trainingKitRemark;

	@Column(name = "training_kit_pia_remark")
	private String trainingKitPiaRemark;

	@Column(name = "training_kit_attachment")
	private String trainingKitAttachment;

	@Column(name = "bilingual_id_card_qid")
	private int bilingualIDCardQid;

	@Column(name = "bilingual_id_card")
	private String bilingualIDCard;

	@Column(name = "bilingual_id_card_remark")
	private String bilingualIDCardRemark;

	@Column(name = "bilingual_id_card_pia_remark")
	private String bilingualIDCardPiaRemark;

	@Column(name = "bilingual_id_card_attachment")
	private String bilingualIDCardAttachment;

	@Column(name = "practical_learning_provided_qid")
	private int practicalLearningProvidedQid;

	@Column(name = "practical_learning_provided")
	private String practicalLearningProvided;

	@Column(name = "practical_learning_provided_remark")
	private String practicalLearningProvidedRemark;

	@Column(name = "practical_learning_provided_pia_remark")
	private String practicalLearningProvidedPiaRemark;

	@Column(name = "practical_learning_provided_attachment")
	private String practicalLearningProvidedAttachment;

	@Column(name = "usage_lab_equipment_qid")
	private int usageLabEquipmentQid;

	@Column(name = "usage_lab_equipment")
	private String usageLabEquipment;

	@Column(name = "usage_lab_equipment_remark")
	private String usageLabEquipmentRemark;

	@Column(name = "usage_lab_equipment_pia_remark")
	private String usageLabEquipmentPiaRemark;

	@Column(name = "usage_lab_equipment_attachment")
	private String usageLabEquipmentAttachment;

	@Column(name = "tablets_uploaded_qid")
	private int tabletsUploadedQid;

	@Column(name = "tablets_uploaded")
	private String tabletsUploaded;

	@Column(name = "tablets_uploaded_remark")
	private String tabletsUploadedRemark;

	@Column(name = "tablets_uploaded_pia_remark")
	private String tabletsUploadedPiaRemark;

	@Column(name = "tablets_uploaded_attachment")
	private String tabletsUploadedAttachment;

	@Column(name = "ip_enabled_camera_footage_assessments_qid")
	private int ipEnabledCameraFootageAssessmentsQid;

	@Column(name = "ip_enabled_camera_footage_assessments")
	private String ipEnabledCameraFootageAssessments;

	@Column(name = "ip_enabled_camera_footage_assessments_remark")
	private String ipEnabledCameraFootageAssessmentsRemark;

	@Column(name = "ip_enabled_camera_footage_assessments_pia_remark")
	private String ipEnabledCameraFootageAssessmentsPiaRemark;

	@Column(name = "ip_enabled_camera_footage_assessments_attachment")
	private String ipEnabledCameraFootageAssessmentsAttachment;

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
