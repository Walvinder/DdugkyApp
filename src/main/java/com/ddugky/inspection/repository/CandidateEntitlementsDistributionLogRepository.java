package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.CandidateEntitlementsDistributionLog;

public interface CandidateEntitlementsDistributionLogRepository
		extends JpaRepository<CandidateEntitlementsDistributionLog, Long> {

	@Query(value = """
			SELECT t.id, t.inspection_id, t.batch_id, t.candidate_id, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_inspection_candidate_entitlements_distribution t 
			CROSS JOIN LATERAL (VALUES('bank_account_opened', t.bank_account_opened_qid, t.bank_account_opened, t.bank_account_opened_remark), 
			('entitlements_paid', t.entitlements_paid_qid, t.entitlements_paid, t.entitlements_paid_remark), 
			('insurance_benefits_provided', t.insurance_benefits_provided_qid, t.insurance_benefits_provided, t.insurance_benefits_provided_remark), 
			('medicine_provided', t.medicine_provided_qid, t.medicine_provided, t.medicine_provided_remark), 
			('pads_masks_provided', t.pads_masks_provided_qid, t.pads_masks_provided, t.pads_masks_provided_remark), 
			('received_free_training_material', t.received_free_training_material_qid, t.received_free_training_material, t.received_free_training_material_remark), 
			('to_fro_entitlement_paid', t.to_fro_entitlement_paid_qid, t.to_fro_entitlement_paid, t.to_fro_entitlement_paid_remark), 
			('training_free', t.training_free_qid, t.training_free, t.training_free_remark), 
			('uniform_provided_infirst_month', t.uniform_provided_infirst_month_qid, t.uniform_provided_infirst_month, t.uniform_provided_infirst_month_remark) 
			) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
						""", nativeQuery = true)
	List<Object[]> getCandidateEntitlementsDistributionList(int inspectionId);

	@Query(value = """
			select * from ddugky_inspection_candidate_entitlements_distribution_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""", nativeQuery = true)
	CandidateEntitlementsDistributionLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);

}
