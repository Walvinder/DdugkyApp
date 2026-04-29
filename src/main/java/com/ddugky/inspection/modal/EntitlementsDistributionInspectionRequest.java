package com.ddugky.inspection.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntitlementsDistributionInspectionRequest {
	private String appVersion;
	private int inspectionId;
	private String candidateId;
	private int batchId;
	private int trainingFreeQid;
	private String trainingFree;
	private String trainingFreeRemark;
	private String trainingFreePiaRemark;
	private int bankAccountOpenedQid;
	private String bankAccountOpened;
	private String bankAccountOpenedRemark;
	private String bankAccountOpenedPiaRemark;
	private int entitlementsPaidQid;
	private String entitlementsPaid;
	private String entitlementsPaidRemark;
	private String entitlementsPaidPiaRemark;
	private int receivedFreeTrainingMaterialQid;
	private String receivedFreeTrainingMaterial;
	private String receivedFreeTrainingMaterialRemark;
	private String receivedFreeTrainingMaterialPiaRemark;
	private int uniformProvidedinFirstMonthQid;
	private String uniformProvidedinFirstMonth;
	private String uniformProvidedinFirstMonthRemark;
	private String uniformProvidedinFirstMonthPiaRemark;
	private int padsMasksProvidedQid;
	private String padsMasksProvided;
	private String padsMasksProvidedRemark;
	private String padsMasksProvidedPiaRemark;
	private int medicineProvidedQid;
	private String medicineProvided;
	private String medicineProvidedRemark;
	private String medicineProvidedPiaRemark;
	private int insuranceBenefitsProvidedQid;
	private String insuranceBenefitsProvided;
	private String insuranceBenefitsProvidedRemark;
	private String insuranceBenefitsProvidedPiaRemark;
	private int toFroEntitlementPaidQid;
	private String toFroEntitlementPaid;
	private String toFroEntitlementPaidRemark;
	private String toFroEntitlementPaidPiaRemark;
}
