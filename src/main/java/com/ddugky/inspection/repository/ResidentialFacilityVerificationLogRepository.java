package com.ddugky.inspection.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.inspection.entity.ResidentialFacilityVerificationLog;

public interface ResidentialFacilityVerificationLogRepository
		extends JpaRepository<ResidentialFacilityVerificationLog, Long> {

	@Query(value = """
			SELECT t.id, t.inspection_id, t.batch_id, t.candidate_id, v.qid, v.answer, v.remark, t.level_cd, t.org_id, t.hr_id, t.entity_code,
			t.created_on, t.created_by FROM public.ddugky_inspection_residential_facility_verification t 
			CROSS JOIN LATERAL (VALUES('basic_information_board',t.basic_information_board_qid,t.basic_information_board,
			t.basic_information_board_remark),('biometric_attendance',t.biometric_attendance_qid,
			t.biometric_attendance,t.biometric_attendance_remark),('contact_details_board',
			t.contact_details_board_qid,t.contact_details_board,t.contact_details_board_remark),
			('dining_recreation_space',t.dining_recreation_space_qid,t.dining_recreation_space,
			t.dining_recreation_space_remark),('doctor_on_call',t.doctor_on_call_qid,
			t.doctor_on_call,t.doctor_on_call_remark),('drinking_water_available',
			t.drinking_water_available_qid,t.drinking_water_available,t.drinking_water_available_remark
			),('entitlement_responsibilities_board',t.entitlement_responsibilities_board_qid,
			t.entitlement_responsibilities_board,t.entitlement_responsibilities_board_remark),
			('first_aid_kit',t.first_aid_kit_qid,t.first_aid_kit,t.first_aid_kit_remark),
			('food_as_per_menu',t.food_as_per_menu_qid,t.food_as_per_menu,
			t.food_as_per_menu_remark),('food_committee_formed',t.food_committee_formed_qid,t.food_committee_formed,
			t.food_committee_formed_remark),('food_quality_hygiene',t.food_quality_hygiene_qid,t.food_quality_hygiene,
			t.food_quality_hygiene_remark),('genset_power_cut',t.genset_power_cut_qid,t.genset_power_cut,
			t.genset_power_cut_remark),('grievance_register',t.grievance_register_qid,t.grievance_register,
			t.grievance_register_remark),('grievance_register_accessible',t.grievance_register_accessible_qid,
			t.grievance_register_accessible,t.grievance_register_accessible_remark),('grievances_addressed_properly',
			t.grievances_addressed_properly_qid,t.grievances_addressed_properly,t.grievances_addressed_properly_remark),
			('hostel_hygienic_conditions',t.hostel_hygienic_conditions_qid,t.hostel_hygienic_conditions,
			t.hostel_hygienic_conditions_remark),('hostel_name_board_available',t.hostel_name_board_available_qid,
			t.hostel_name_board_available,t.hostel_name_board_available_remark),('individual_bed',t.individual_bed_qid,t.individual_bed,
			t.individual_bed_remark),('indoor_games_equipment',t.indoor_games_equipment_qid,t.indoor_games_equipment,
			t.indoor_games_equipment_remark),('kitchen_dining_hygienic',t.kitchen_dining_hygienic_qid,
			t.kitchen_dining_hygienic,t.kitchen_dining_hygienic_remark),('number_of_washbasins',
			t.number_of_washbasins_qid,t.number_of_washbasins,t.number_of_washbasins_remark),
			('overhead_tank_cleaned',t.overhead_tank_cleaned_qid,t.overhead_tank_cleaned,
			t.overhead_tank_cleaned_remark),('pickup_drop_facility',t.pickup_drop_facility_qid,
			t.pickup_drop_facility,t.pickup_drop_facility_remark),('quarterly_health_checkup',
			t.quarterly_health_checkup_qid,t.quarterly_health_checkup,t.quarterly_health_checkup_remark),
			('security_warden_present',t.security_warden_present_qid,t.security_warden_present,
			t.security_warden_present_remark),('separate_hostels',t.separate_hostels_qid,t.separate_hostels,
			t.separate_hostels_remark),('toilet_hygiene_maintained',t.toilet_hygiene_maintained_qid,
			t.toilet_hygiene_maintained,t.toilet_hygiene_maintained_remark),('toilet_signage',
			t.toilet_signage_qid,t.toilet_signage,t.toilet_signage_remark),('tv_cable_available',
			t.tv_cable_available_qid,t.tv_cable_available,t.tv_cable_available_remark),
			('warden_police_verification',t.warden_police_verification_qid,t.warden_police_verification,
			t.warden_police_verification_remark)) AS v(question_type, qid, answer, remark) WHERE inspection_id = ?1
															""", nativeQuery = true)
	List<Object[]> getCandidatetrainingCenterList(int inspectionId);

	@Query(value = """
			select * from ddugky_inspection_residential_facility_verification_log where inspection_id = ?1 and batch_id = ?2 and candidate_id = ?3 and question_id = ?4
			""", nativeQuery = true)
	ResidentialFacilityVerificationLog getInstanceByIds(int inspectionId, int batchId, String candidateId, int questionId);

}
