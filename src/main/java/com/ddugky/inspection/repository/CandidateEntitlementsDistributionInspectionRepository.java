package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidateEntitlementsDistributionInspection;

public interface CandidateEntitlementsDistributionInspectionRepository
		extends JpaRepository<CandidateEntitlementsDistributionInspection, Long> {

	@Query(value = "select * from ddugky_inspection_candidate_entitlements_distribution where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	CandidateEntitlementsDistributionInspection getInstanceById(int inspectionId, int batchId, String candidateId);

	@Query(value = "select inspection_id,batch_id,candidate_id,training_free_qid,training_free,training_free_remark, "
			+ "bank_account_opened_qid,bank_account_opened,bank_account_opened_remark,entitlements_paid_qid,entitlements_paid, "
			+ "entitlements_paid_remark,received_free_training_material_qid,received_free_training_material,received_free_training_material_remark, "
			+ "uniform_provided_infirst_month_qid,uniform_provided_infirst_month,uniform_provided_infirst_month_remark,pads_masks_provided_qid, "
			+ "pads_masks_provided,pads_masks_provided_remark,medicine_provided_qid,medicine_provided,medicine_provided_remark, "
			+ "insurance_benefits_provided_qid,insurance_benefits_provided,insurance_benefits_provided_remark,"
			+ "to_fro_entitlement_paid_qid, to_fro_entitlement_paid , to_fro_entitlement_paid_remark "
			+ "from ddugky_inspection_candidate_entitlements_distribution where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and org_id = ?4", nativeQuery = true)
	List<Object[]> getEntitlementsDistributionInspectionDetailsList(int inspectionId, int batchId, String candidateId, String orgId);

	@Query(value = """
			SELECT NOT EXISTS (SELECT 1 FROM inspection_ongoing_batch_candidate_details d 
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_inspection_candidate_entitlements_distribution i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	boolean checkCandidateEntitlementsDistributionFlag(int inspectionId, String orgId);

}
