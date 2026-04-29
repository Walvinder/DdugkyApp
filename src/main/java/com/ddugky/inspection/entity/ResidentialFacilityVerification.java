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
@Table(name = "ddugky_inspection_residential_facility_verification")
public class ResidentialFacilityVerification {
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

	@Column(name = "separate_hostels_qid")
	private int separateHostelsQid;
	
	@Column(name = "separate_hostels")
	private String separateHostels;
	
	@Column(name = "separate_hostels_remark")
	private String separateHostelsRemark;
	
	@Column(name = "separate_hostels_pia_remark")
	private String separateHostelsPiaRemark;

	@Column(name = "hostel_name_board_available_qid")
	private int hostelNameBoardAvailableQid;
	
	@Column(name = "hostel_name_board_available")
	private String hostelNameBoardAvailable;
	
	@Column(name = "hostel_name_board_available_remark")
	private String hostelNameBoardAvailableRemark;
	
	@Column(name = "hostel_name_board_available_pia_remark")
	private String hostelNameBoardAvailablePiaRemark;
	
	@Column(name = "contact_details_board_qid")
	private int contactDetailsBoardQid;

	@Column(name = "contact_details_board")
	private String contactDetailsBoard;

	@Column(name = "contact_details_board_remark")
	private String contactDetailsBoardRemark;

	@Column(name = "contact_details_board_pia_remark")
	private String contactDetailsBoardPiaRemark;


	@Column(name = "entitlement_responsibilities_board_qid")
	private int entitlementResponsibilitiesBoardQid;

	@Column(name = "entitlement_responsibilities_board")
	private String entitlementResponsibilitiesBoard;

	@Column(name = "entitlement_responsibilities_board_remark")
	private String entitlementResponsibilitiesBoardRemark;

	@Column(name = "entitlement_responsibilities_board_pia_remark")
	private String entitlementResponsibilitiesBoardPiaRemark;


	@Column(name = "basic_information_board_qid")
	private int basicInformationBoardQid;

	@Column(name = "basic_information_board")
	private String basicInformationBoard;

	@Column(name = "basic_information_board_remark")
	private String basicInformationBoardRemark;

	@Column(name = "basic_information_board_pia_remark")
	private String basicInformationBoardPiaRemark;


	@Column(name = "biometric_attendance_qid")
	private int biometricAttendanceQid;

	@Column(name = "biometric_attendance")
	private String biometricAttendance;

	@Column(name = "biometric_attendance_remark")
	private String biometricAttendanceRemark;

	@Column(name = "biometric_attendance_pia_remark")
	private String biometricAttendancePiaRemark;


	@Column(name = "pickup_drop_facility_qid")
	private int pickupDropFacilityQid;

	@Column(name = "pickup_drop_facility")
	private String pickupDropFacility;

	@Column(name = "pickup_drop_facility_remark")
	private String pickupDropFacilityRemark;

	@Column(name = "pickup_drop_facility_pia_remark")
	private String pickupDropFacilityPiaRemark;


	@Column(name = "grievance_register_qid")
	private int grievanceRegisterQid;

	@Column(name = "grievance_register")
	private String grievanceRegister;

	@Column(name = "grievance_register_remark")
	private String grievanceRegisterRemark;

	@Column(name = "grievance_register_pia_remark")
	private String grievanceRegisterPiaRemark;


	@Column(name = "individual_bed_qid")
	private int individualBedQid;

	@Column(name = "individual_bed")
	private String individualBed;

	@Column(name = "individual_bed_remark")
	private String individualBedRemark;

	@Column(name = "individual_bed_pia_remark")
	private String individualBedPiaRemark;


	@Column(name = "kitchen_dining_hygienic_qid")
	private int kitchenDiningHygienicQid;

	@Column(name = "kitchen_dining_hygienic")
	private String kitchenDiningHygienic;

	@Column(name = "kitchen_dining_hygienic_remark")
	private String kitchenDiningHygienicRemark;

	@Column(name = "kitchen_dining_hygienic_pia_remark")
	private String kitchenDiningHygienicPiaRemark;


	@Column(name = "dining_recreation_space_qid")
	private int diningRecreationSpaceQid;

	@Column(name = "dining_recreation_space")
	private String diningRecreationSpace;

	@Column(name = "dining_recreation_space_remark")
	private String diningRecreationSpaceRemark;

	@Column(name = "dining_recreation_space_pia_remark")
	private String diningRecreationSpacePiaRemark;


	@Column(name = "number_of_washbasins_qid")
	private int numberOfWashbasinsQid;

	@Column(name = "number_of_washbasins")
	private String numberOfWashbasins;

	@Column(name = "number_of_washbasins_remark")
	private String numberOfWashbasinsRemark;

	@Column(name = "number_of_washbasins_pia_remark")
	private String numberOfWashbasinsPiaRemark;


	@Column(name = "toilet_signage_qid")
	private int toiletSignageQid;

	@Column(name = "toilet_signage")
	private String toiletSignage;

	@Column(name = "toilet_signage_remark")
	private String toiletSignageRemark;

	@Column(name = "toilet_signage_pia_remark")
	private String toiletSignagePiaRemark;


	@Column(name = "food_quality_hygiene_qid")
	private int foodQualityHygieneQid;

	@Column(name = "food_quality_hygiene")
	private String foodQualityHygiene;

	@Column(name = "food_quality_hygiene_remark")
	private String foodQualityHygieneRemark;

	@Column(name = "food_quality_hygiene_pia_remark")
	private String foodQualityHygienePiaRemark;


	@Column(name = "food_committee_formed_qid")
	private int foodCommitteeFormedQid;

	@Column(name = "food_committee_formed")
	private String foodCommitteeFormed;

	@Column(name = "food_committee_formed_remark")
	private String foodCommitteeFormedRemark;

	@Column(name = "food_committee_formed_pia_remark")
	private String foodCommitteeFormedPiaRemark;


	@Column(name = "food_as_per_menu_qid")
	private int foodAsPerMenuQid;

	@Column(name = "food_as_per_menu")
	private String foodAsPerMenu;

	@Column(name = "food_as_per_menu_remark")
	private String foodAsPerMenuRemark;

	@Column(name = "food_as_per_menu_pia_remark")
	private String foodAsPerMenuPiaRemark;


	@Column(name = "drinking_water_available_qid")
	private int drinkingWaterAvailableQid;

	@Column(name = "drinking_water_available")
	private String drinkingWaterAvailable;

	@Column(name = "drinking_water_available_remark")
	private String drinkingWaterAvailableRemark;

	@Column(name = "drinking_water_available_pia_remark")
	private String drinkingWaterAvailablePiaRemark;


	@Column(name = "toilet_hygiene_maintained_qid")
	private int toiletHygieneMaintainedQid;

	@Column(name = "toilet_hygiene_maintained")
	private String toiletHygieneMaintained;

	@Column(name = "toilet_hygiene_maintained_remark")
	private String toiletHygieneMaintainedRemark;

	@Column(name = "toilet_hygiene_maintained_pia_remark")
	private String toiletHygieneMaintainedPiaRemark;


	@Column(name = "overhead_tank_cleaned_qid")
	private int overheadTankCleanedQid;

	@Column(name = "overhead_tank_cleaned")
	private String overheadTankCleaned;

	@Column(name = "overhead_tank_cleaned_remark")
	private String overheadTankCleanedRemark;

	@Column(name = "overhead_tank_cleaned_pia_remark")
	private String overheadTankCleanedPiaRemark;


	@Column(name = "quarterly_health_checkup_qid")
	private int quarterlyHealthCheckupQid;

	@Column(name = "quarterly_health_checkup")
	private String quarterlyHealthCheckup;

	@Column(name = "quarterly_health_checkup_remark")
	private String quarterlyHealthCheckupRemark;

	@Column(name = "quarterly_health_checkup_pia_remark")
	private String quarterlyHealthCheckupPiaRemark;


	@Column(name = "first_aid_kit_qid")
	private int firstAidKitQid;

	@Column(name = "first_aid_kit")
	private String firstAidKit;

	@Column(name = "first_aid_kit_remark")
	private String firstAidKitRemark;

	@Column(name = "first_aid_kit_pia_remark")
	private String firstAidKitPiaRemark;


	@Column(name = "doctor_on_call_qid")
	private int doctorOnCallQid;

	@Column(name = "doctor_on_call")
	private String doctorOnCall;

	@Column(name = "doctor_on_call_remark")
	private String doctorOnCallRemark;

	@Column(name = "doctor_on_call_pia_remark")
	private String doctorOnCallPiaRemark;


	@Column(name = "security_warden_present_qid")
	private int securityWardenPresentQid;

	@Column(name = "security_warden_present")
	private String securityWardenPresent;

	@Column(name = "security_warden_present_remark")
	private String securityWardenPresentRemark;

	@Column(name = "security_warden_present_pia_remark")
	private String securityWardenPresentPiaRemark;


	@Column(name = "genset_power_cut_qid")
	private int gensetPowerCutQid;

	@Column(name = "genset_power_cut")
	private String gensetPowerCut;

	@Column(name = "genset_power_cut_remark")
	private String gensetPowerCutRemark;

	@Column(name = "genset_power_cut_pia_remark")
	private String gensetPowerCutPiaRemark;


	@Column(name = "tv_cable_available_qid")
	private int tvCableAvailableQid;

	@Column(name = "tv_cable_available")
	private String tvCableAvailable;

	@Column(name = "tv_cable_available_remark")
	private String tvCableAvailableRemark;

	@Column(name = "tv_cable_available_pia_remark")
	private String tvCableAvailablePiaRemark;


	@Column(name = "indoor_games_equipment_qid")
	private int indoorGamesEquipmentQid;

	@Column(name = "indoor_games_equipment")
	private String indoorGamesEquipment;

	@Column(name = "indoor_games_equipment_remark")
	private String indoorGamesEquipmentRemark;

	@Column(name = "indoor_games_equipment_pia_remark")
	private String indoorGamesEquipmentPiaRemark;

	@Column(name = "warden_police_verification_qid")
	private int wardenPoliceVerificationQid;

	@Column(name = "warden_police_verification")
	private String wardenPoliceVerification;

	@Column(name = "warden_police_verification_remark")
	private String wardenPoliceVerificationRemark;

	@Column(name = "warden_police_verification_pia_remark")
	private String wardenPoliceVerificationPiaRemark;
	
	@Column(name="grievance_register_accessible_qid")
	private int grievanceRegisterAccessibleQid;

	@Column(name="grievance_register_accessible")
	private String grievanceRegisterAccessible;

	@Column(name="grievance_register_accessible_remark")
	private String grievanceRegisterAccessibleRemark;

	@Column(name="grievance_register_accessible_pia_remark")
	private String grievanceRegisterAccessiblePiaRemark;

	@Column(name="grievances_addressed_properly_qid")
	private int grievancesAddressedProperlyQid;

	@Column(name="grievances_addressed_properly")
	private String grievancesAddressedProperly;

	@Column(name="grievances_addressed_properly_remark")
	private String grievancesAddressedProperlyRemark;

	@Column(name="grievances_addressed_properly_pia_remark")
	private String grievancesAddressedProperlyPiaRemark;

	@Column(name="hostel_hygienic_conditions_qid")
	private int hostelHygienicConditionsQid;

	@Column(name="hostel_hygienic_conditions")
	private String hostelHygienicConditions;

	@Column(name="hostel_hygienic_conditions_remark")
	private String hostelHygienicConditionsRemark;

	@Column(name="hostel_hygienic_conditions_pia_remark")
	private String hostelHygienicConditionsPiaRemark;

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
