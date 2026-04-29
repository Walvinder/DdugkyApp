package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.LearningMaterialVerificationLog;

public interface LearningMaterialVerificationLogRepository
		extends JpaRepository<LearningMaterialVerificationLog, Long> {

	@Query(value = """
			SELECT t.id, t.inspection_id, t.batch_id, t.candidate_id, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_inspection_learning_material_verification t 
			CROSS JOIN LATERAL (VALUES ('bilingual_id_card', t.bilingual_id_card_qid, t.bilingual_id_card, t.bilingual_id_card_remark),
			('bilingual_tlm_english_skills', t.bilingual_tlm_english_skills_qid, t.bilingual_tlm_english_skills, t.bilingual_tlm_english_skills_remark),
			('bilingual_tlm_it_skills', t.bilingual_tlm_it_skills_qid, t.bilingual_tlm_it_skills, t.bilingual_tlm_it_skills_remark),
			('bilingual_tlm_soft_skills', t.bilingual_tlm_soft_skills_qid, t.bilingual_tlm_soft_skills, t.bilingual_tlm_soft_skills_remark),
			('domain_curriculum', t.domain_curriculum_qid, t.domain_curriculum, t.domain_curriculum_remark),
			('ip_enabled_camera_footage_assessments', t.ip_enabled_camera_footage_assessments_qid, t.ip_enabled_camera_footage_assessments, t.ip_enabled_camera_footage_assessments_remark),
			('practical_learning_provided', t.practical_learning_provided_qid, t.practical_learning_provided, t.practical_learning_provided_remark),
			('tablets_uploaded', t.tablets_uploaded_qid, t.tablets_uploaded, t.tablets_uploaded_remark),
			('training_kit', t.training_kit_qid, t.training_kit, t.training_kit_remark),
			('usage_lab_equipment', t.usage_lab_equipment_qid, t.usage_lab_equipment, t.usage_lab_equipment_remark) 
			) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getDistributedTeachingLearningMaterialList(int inspectionId);

	@Query(value = """
			select * from ddugky_inspection_learning_material_verification_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""",nativeQuery = true)
	LearningMaterialVerificationLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);

}
