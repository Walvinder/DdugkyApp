package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.DistributedTeachingLearningMaterialInspectionEntity;

public interface DistributedTeachingLearningMaterialInspectionRepository
		extends JpaRepository<DistributedTeachingLearningMaterialInspectionEntity, Long> {

	@Query(value = "select * from ddugky_inspection_learning_material_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	DistributedTeachingLearningMaterialInspectionEntity getInstanceById(int inspectionId, int batchId,
			String candidateId);

	@Query(value = "select id,inspection_id,batch_id,candidate_id,domain_curriculum_qid,domain_curriculum, domain_curriculum_remark,domain_curriculum_attachment, "
			+ "bilingual_tlm_it_skills_qid,bilingual_tlm_it_skills,bilingual_tlm_it_skills_remark,bilingual_tlm_it_skills_attachment, "
			+ "bilingual_tlm_soft_skills_qid,bilingual_tlm_soft_skills,bilingual_tlm_soft_skills_remark,bilingual_tlm_soft_skills_attachment, "
			+ "bilingual_tlm_english_skills_qid,bilingual_tlm_english_skills,bilingual_tlm_english_skills_remark,bilingual_tlm_english_skills_attachment, "
			+ "training_kit_qid,training_kit,training_kit_remark,training_kit_attachment,bilingual_id_card_qid,bilingual_id_card,bilingual_id_card_remark, "
			+ "bilingual_id_card_attachment,practical_learning_provided_qid,practical_learning_provided,practical_learning_provided_remark, "
			+ "practical_learning_provided_attachment,usage_lab_equipment_qid,usage_lab_equipment,usage_lab_equipment_remark,usage_lab_equipment_attachment, "
			+ "tablets_uploaded_qid,tablets_uploaded,tablets_uploaded_remark,tablets_uploaded_attachment,ip_enabled_camera_footage_assessments_qid, "
			+ "ip_enabled_camera_footage_assessments,ip_enabled_camera_footage_assessments_remark,ip_enabled_camera_footage_assessments_attachment "
			+ "from ddugky_inspection_learning_material_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and org_id = ?4", nativeQuery = true)
	List<Object[]> getDistributedLearningMaterialInspectionDetailsList(int inspectionId, int batchId,
			String candidateId, String orgId);

	@Query(value = """
			SELECT NOT EXISTS (SELECT 1 FROM inspection_ongoing_batch_candidate_details d 
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_inspection_learning_material_verification i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	boolean checkDistributedTeachingLearningMaterialFlag(int inspectionId, String orgId);

}
