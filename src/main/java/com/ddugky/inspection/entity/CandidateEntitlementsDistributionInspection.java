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
@Table(name = "ddugky_inspection_candidate_entitlements_distribution")
public class CandidateEntitlementsDistributionInspection {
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
	
	@Column(name="training_free_qid")
	private int trainingFreeQid;
	
	@Column(name="training_free")
	private String trainingFree;
	
	@Column(name="training_free_remark")
	private String trainingFreeRemark;
	
	@Column(name="training_free_pia_remark")
	private String trainingFreePiaRemark;
	
	@Column(name="bank_account_opened_qid")
	private int bankAccountOpenedQid;
	
	@Column(name="bank_account_opened")
	private String bankAccountOpened;
	
	@Column(name="bank_account_opened_remark")
	private String bankAccountOpenedRemark;
	
	@Column(name="bank_account_opened_pia_remark")
	private String bankAccountOpenedPiaRemark;
	
	@Column(name="entitlements_paid_qid")
	private int entitlementsPaidQid;
	
	@Column(name="entitlements_paid")
	private String entitlementsPaid;
	
	@Column(name="entitlements_paid_remark")
	private String entitlementsPaidRemark;
	
	@Column(name="entitlements_paid_pia_remark")
	private String entitlementsPaidPiaRemark;
	
	@Column(name="received_free_training_material_qid")
	private int receivedFreeTrainingMaterialQid;
	
	@Column(name="received_free_training_material")
	private String receivedFreeTrainingMaterial;
	
	@Column(name="received_free_training_material_remark")
	private String receivedFreeTrainingMaterialRemark;
	
	@Column(name="received_free_training_material_pia_remark")
	private String receivedFreeTrainingMaterialPiaRemark;
	
	@Column(name="uniform_provided_infirst_month_qid")
	private int uniformProvidedinFirstMonthQid;
	
	@Column(name="uniform_provided_infirst_month")
	private String uniformProvidedinFirstMonth;
	
	@Column(name="uniform_provided_infirst_month_remark")
	private String uniformProvidedinFirstMonthRemark;
	
	@Column(name="uniform_provided_infirst_month_pia_remark")
	private String uniformProvidedinFirstMonthPiaRemark;
	
	@Column(name="pads_masks_provided_qid")
	private int padsMasksProvidedQid;
	
	@Column(name="pads_masks_provided")
	private String padsMasksProvided;
	
	@Column(name="pads_masks_provided_remark")
	private String padsMasksProvidedRemark;
	
	@Column(name="pads_masks_provided_pia_remark")
	private String padsMasksProvidedPiaRemark;
	
	@Column(name="medicine_provided_qid")
	private int medicineProvidedQid;
	
	@Column(name="medicine_provided")
	private String medicineProvided;
	
	@Column(name="medicine_provided_remark")
	private String medicineProvidedRemark;
	
	@Column(name="medicine_provided_pia_remark")
	private String medicineProvidedPiaRemark;
	
	@Column(name="insurance_benefits_provided_qid")
	private int insuranceBenefitsProvidedQid;
	
	@Column(name="insurance_benefits_provided")
	private String insuranceBenefitsProvided;
	
	@Column(name="insurance_benefits_provided_remark")
	private String insuranceBenefitsProvidedRemark;
	
	@Column(name="insurance_benefits_provided_pia_remark")
	private String insuranceBenefitsProvidedPiaRemark;
	
	@Column(name="to_fro_entitlement_paid_qid")
	private int toFroEntitlementPaidQid;

	@Column(name="to_fro_entitlement_paid")
	private String toFroEntitlementPaid;

	@Column(name="to_fro_entitlement_paid_remark")
	private String toFroEntitlementPaidRemark;

	@Column(name="to_fro_entitlement_paid_pia_remark")
	private String toFroEntitlementPaidPiaRemark;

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
