package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.ResidentialFacilityVerification;

public interface ResidentialFacilityVerificationRepository
		extends JpaRepository<ResidentialFacilityVerification, Long> {

	@Query(value = "select * from ddugky_inspection_residential_facility_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3", nativeQuery = true)
	ResidentialFacilityVerification getInstanceById(int inspectionId, int batchId, String candidateId);

	@Query(value = "SELECT inspection_id, batch_id, candidate_id, separate_hostels_qid, separate_hostels, separate_hostels_remark, hostel_name_board_available_qid,  "
			+ "hostel_name_board_available, hostel_name_board_available_remark, contact_details_board_qid, contact_details_board, contact_details_board_remark, "
			+ "entitlement_responsibilities_board_qid, entitlement_responsibilities_board, entitlement_responsibilities_board_remark, basic_information_board_qid, "
			+ "basic_information_board, basic_information_board_remark, biometric_attendance_qid, biometric_attendance, biometric_attendance_remark, pickup_drop_facility_qid, "
			+ "pickup_drop_facility, pickup_drop_facility_remark, grievance_register_qid, grievance_register, grievance_register_remark, individual_bed_qid, individual_bed, "
			+ "individual_bed_remark, kitchen_dining_hygienic_qid, kitchen_dining_hygienic, kitchen_dining_hygienic_remark, dining_recreation_space_qid, dining_recreation_space, "
			+ "dining_recreation_space_remark, number_of_washbasins_qid, number_of_washbasins, number_of_washbasins_remark, toilet_signage_qid, toilet_signage,  "
			+ "toilet_signage_remark, food_quality_hygiene_qid, food_quality_hygiene, food_quality_hygiene_remark, food_committee_formed_qid, food_committee_formed, "
			+ "food_committee_formed_remark, food_as_per_menu_qid, food_as_per_menu, food_as_per_menu_remark, drinking_water_available_qid, drinking_water_available, "
			+ "drinking_water_available_remark, toilet_hygiene_maintained_qid, toilet_hygiene_maintained, toilet_hygiene_maintained_remark, overhead_tank_cleaned_qid, "
			+ "overhead_tank_cleaned, overhead_tank_cleaned_remark, quarterly_health_checkup_qid, quarterly_health_checkup, quarterly_health_checkup_remark, first_aid_kit_qid, "
			+ "first_aid_kit, first_aid_kit_remark, doctor_on_call_qid, doctor_on_call, doctor_on_call_remark, security_warden_present_qid, security_warden_present, "
			+ "security_warden_present_remark, genset_power_cut_qid, genset_power_cut, genset_power_cut_remark, tv_cable_available_qid, tv_cable_available,  "
			+ "tv_cable_available_remark, indoor_games_equipment_qid, indoor_games_equipment, indoor_games_equipment_remark, warden_police_verification_qid,  "
			+ "warden_police_verification, warden_police_verification_remark, grievance_register_accessible_qid,grievance_register_accessible,grievance_register_accessible_remark,"
			+ "grievances_addressed_properly_qid, grievances_addressed_properly, grievances_addressed_properly_remark,"
			+ "hostel_hygienic_conditions_qid, hostel_hygienic_conditions, hostel_hygienic_conditions_remark  "
			+ "FROM ddugky_inspection_residential_facility_verification where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and org_id = ?4", nativeQuery = true)
	List<Object[]> getResidentialFacilityVerificationDetailsList(int inspectionId, int batchId, String candidateId,
			String orgId);

	@Query(value = """
			SELECT NOT EXISTS (SELECT 1 FROM inspection_ongoing_batch_candidate_details d 
			WHERE d.inspection_id = ?1 AND d.org_id = ?2 AND NOT EXISTS ( SELECT 1 
			FROM ddugky_inspection_residential_facility_verification i WHERE i.inspection_id = d.inspection_id 
			AND i.org_id = d.org_id AND i.candidate_id = d.candidate_id)) AS all_candidates_present 
						""", nativeQuery = true)
	boolean checkResidentialFacilityFlag(int inspectionId, String orgId);

	@Query(value = "select training_center_nature from training_centers where id = ?1", nativeQuery = true)
	String getTrainingCenterRfType(int trainingCenterId);

}
