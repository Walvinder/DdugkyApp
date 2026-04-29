package com.ddugky.fieldVarification.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "captive_empanelment")
public class CaptiveEmpanelmentEntity {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "captive_empanelment_id")
	    private Integer captiveEmpanelmentId;

	    @Column(name = "pia_code")
	    private String piaCode;

	    @Column(name = "ekyc_id")
	    private String ekycId;

	    @Column(name = "pia_registration")
	    private String piaRegistration;

	    @Column(name = "pia_name")
	    private String piaName;

	    @Column(name = "prn_state_name")
	    private String prnStateName;

	    @Column(name = "website")
	    private String website;

	    @Column(name = "pia_confirm_date")
	    private LocalDateTime piaConfirmDate;

	    @Column(name = "reg_number")
	    private String regNumber;

	    @Column(name = "inception_date")
	    private LocalDateTime inceptionDate;

	    @Column(name = "reg_act_name")
	    private String regActName;

	    @Column(name = "inception_number")
	    private String inceptionNumber;

	    @Column(name = "business_type")
	    private String businessType;

	    @Column(name = "pan_number")
	    private String panNumber;

	    @Column(name = "tan_number")
	    private String tanNumber;

	    @Column(name = "gst_number")
	    private String gstNumber;

	    @Column(name = "state_code")
	    private String stateCode;

	    @Column(name = "state_name")
	    private String stateName;

	    @Column(name = "district_code")
	    private String districtCode;

	    @Column(name = "district_name")
	    private String districtName;

	    @Column(name = "address_line1")
	    private String addressLine1;

	    @Column(name = "address_line2")
	    private String addressLine2;

	    @Column(name = "email_id")
	    private String emailId;

	    @Column(name = "office_number")
	    private String officeNumber;

	    @Column(name = "office_fax")
	    private String officeFax;

	    @Column(name = "pin_code")
	    private String pinCode;

	    @Column(name = "epfo_number")
	    private String epfoNumber;

	    @Column(name = "esic_number")
	    private String esicNumber;

	    @Column(name = "factory_reg_no")
	    private String factoryRegNo;

	    @Column(name = "training_start_date")
	    private LocalDateTime trainingStartDate;

	    @Column(name = "total_training_exp")
	    private String totalTrainingExp;

	    @Column(name = "training_ifra_as_per_nsqf")
	    private String trainingIfraAsPerNsqf;

	    @Column(name = "ifsc_code")
	    private String ifscCode;

	    @Column(name = "bank_acc_no")
	    private String bankAccNo;

	    @Column(name = "existing_staff_registered_in_epfo")
	    private Integer existingStaffRegisteredInEpfo;

	    @Column(name = "status")
	    private String status;

	    @Column(name = "entered_by")
	    private String enteredBy;

	    @Column(name = "entered_on")
	    private LocalDateTime enteredOn;

	    @Column(name = "hr_id")
	    private String hrId;

	    @Column(name = "org_id")
	    private String orgId;

	    @Column(name = "entity_code")
	    private String entityCode;

	    @Column(name = "assessment_parameter")
	    private String assessmentParameter;

	    @Column(name = "authority_certificate")
	    private String authorityCertificate;

	    @Column(name = "bank_account_document")
	    private String bankAccountDocument;

	    @Column(name = "bank_branch_address")
	    private String bankBranchAddress;

	    @Column(name = "bank_branch_name")
	    private String bankBranchName;

	    @Column(name = "bank_name")
	    private String bankName;

	    @Column(name = "cover_letter")
	    private String coverLetter;

	    @Column(name = "eoi_number")
	    private String eoiNumber;

	    @Column(name = "eoi_state_code")
	    private String eoiStateCode;

	    @Column(name = "epfo_document")
	    private String epfoDocument;

	    @Column(name = "esic_document")
	    private String esicDocument;

	    @Column(name = "factory_block_code")
	    private String factoryBlockCode;

	    @Column(name = "factory_district_code")
	    private String factoryDistrictCode;

	    @Column(name = "factory_pin_code")
	    private String factoryPinCode;

	    @Column(name = "factory_reg_date_till")
	    private LocalDateTime factoryRegDateTill;

	    @Column(name = "factory_reg_document")
	    private String factoryRegDocument;

	    @Column(name = "factory_state_code")
	    private String factoryStateCode;

	    @Column(name = "factory_street1")
	    private String factoryStreet1;

	    @Column(name = "factory_street2")
	    private String factoryStreet2;

	    @Column(name = "organisation_details")
	    private String organisationDetails;

	    @Column(name = "residential_facility_document")
	    private String residentialFacilityDocument;

	    @Column(name = "self_declaration_training_document")
	    private String selfDeclarationTrainingDocument;

	    @Column(name = "self_declaration_document")
	    private String selfDeclarationDocument;

	    @Column(name = "training_centre_photo")
	    private String trainingCentrePhoto;

	    @Column(name = "undertaking_black_listing")
	    private String undertakingBlackListing;

	    @Column(name = "undertaking_litigation")
	    private String undertakingLitigation;

	    @Column(name = "approval_status_slrm_l1")
	    private String approvalStatusSlrmL1;

	    @Column(name = "approval_status_slrm_l2")
	    private String approvalStatusSlrmL2;

	    @Column(name = "approval_status_mord_l1")
	    private String approvalStatusMordL1;

	    @Column(name = "approval_status_mord_l2")
	    private String approvalStatusMordL2;

	    @Column(name = "approval_status_arc_l1")
	    private String approvalStatusArcL1;

	    @Column(name = "approval_status_arc_l2")
	    private String approvalStatusArcL2;

	    @Column(name = "approval_date_slrm_l1")
	    private LocalDateTime approvalDateSlrmL1;

	    @Column(name = "approval_date_slrm_l2")
	    private LocalDateTime approvalDateSlrmL2;

	    @Column(name = "approval_date_mord_l1")
	    private LocalDateTime approvalDateMordL1;

	    @Column(name = "approval_date_mord_l2")
	    private LocalDateTime approvalDateMordL2;

	    @Column(name = "approval_date_arc_l1")
	    private LocalDateTime approvalDateArcL1;

	    @Column(name = "approval_date_arc_l2")
	    private LocalDateTime approvalDateArcL2;

	    @Column(name = "comment")
	    private String comment;

	    @Column(name = "modified_by")
	    private String modifiedBy;

	    @Column(name = "modified_on")
	    private LocalDateTime modifiedOn;
	    
	    @Column(name = "captive_verification_flag")
	    private Boolean captiveVerificationFlag = false;
	
	

}
