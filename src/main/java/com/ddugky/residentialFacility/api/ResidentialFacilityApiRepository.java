package com.ddugky.residentialFacility.api;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.Entity.CommonEntity;

@Repository
public interface ResidentialFacilityApiRepository extends JpaRepository<CommonEntity, Integer> {

	@Query(value = "select sanction_order_id,sanction_order_id sanction_order_name, "
			+ "	(select scheme from project_registration where project_id =san.project_id),state_name, "
			+ "	( select (select trade_name from course_registration where id =cast(trade as integer))  "
			+ "	  from project_registration  where project_id =san.project_id ) "
			+ "	 ,(select (select id from course_registration where id =cast(trade as integer))   "
			+ "	 from project_registration  where project_id =san.project_id )  "
			+ "	 from   sanction_order_details san where prn =?1  ", nativeQuery = true)
	List<Object[]> getSanctionOrderList(String orgId);

	@Query(value = " select id,training_center_name,training_center_nature "
			+ " from training_centers where org_id =?1 and sanction_order =?2  ", nativeQuery = true)
	List<Object[]> getTrainingList(String orgId, String sanctionOrder);

	@Query(value = " SELECT res_facility_id, sanction_order, scheme_name, residential_type, training_centre, house_no, "
			+ " street_no1, street_no2, land_mark, state_code, district_code, block_code, gp_code, village_code,"
			+ "  police_station, email, mobile, pincode, residential_facility_name, type_of_area, latitude, "
			+ " longitude, category_of_tc, dist_bus_stand, dist_auto_stand, dist_rail_stand, dist_from_tc, "
			+ "  ward_name, ward_rmployee_id, ward_email, ward_mobile, pick_up_drop, ward_address, ward_remarks "
			+ "	FROM residential_facility where res_facility_id =?1  ", nativeQuery = true)
	List<Object[]> getFacilityData(Integer facilityId);

	@Query(value = "SELECT ownership, building_area, roof, plastering "
			+ "	FROM public.residential_infrastructure where facility_id =?1;  ", nativeQuery = true)
	List<Object[]> infraDetails(Integer facilityId);

	@Query(value = "select res_facility_id, sanction_order,residential_type,training_centre, residential_facility_name, "
			+ "'address' from public.residential_facility where created_by =?1  ", nativeQuery = true)
	List<Object[]> getDataAtQTeam(String loginId);

	@Query(value = "SELECT conformance_id,  leakages, conformance_ddu, protection_stairs, circulating_area, corridor, "
			+ " securing_wires_done, switch_boards_panel_boards, hostel_name_board, student_entitlement_board, "
			+ " contact_detail_important_people, basic_information_board, food_specification_board, open_space_area "
			+ "	FROM public.residential_conformance where facility_id =?1  ", nativeQuery = true)
	List<Object[]> conformance(Integer facilityId);

	@Query(value = "SELECT 	living_area_id,  room_number, roof_type, false_ceiling, ceiling_height, length, "
			+ " width, area, window_area, air_conditioning, cot, mattress, bed_sheet, storage, info_board, "
			+ " students_permitted, lights, fans FROM public.residential_living_area where facility_id =?1  ", nativeQuery = true)
	List<Object[]> livingArea(Integer facilityId);

	@Query(value = "SELECT res_toilet_id,  type, lights, flooring, running_water, proof_floor, proof_light FROM  "
			+ "public.residential_toilet_detail where facility_id =?1  ", nativeQuery = true)
	List<Object[]> toiletsList(String facilityId);

	@Query(value = "SELECT non_living_id, prepared_food, length, width, area, separate_areas, no_of_seats, wash_area "
			+ "	FROM public.residential_non_living where facility_id = ?1 ", nativeQuery = true)
	List<Object[]> nonLivingArea(Integer facilityId);

	@Query(value = "select indoor_id ,indore_game_name ,indore_game_file from   residential_indoor_games  where facility_id =?1 ", nativeQuery = true)
	List<Object[]> indooreList(Integer facilityId);

	@Query(value = "SELECT hostel_id, hostels_separated, warden_caretaker, security_guards, male_doctor "
			+ "	FROM public.residential_hostel_facility where facility_id =?1 ", nativeQuery = true)
	List<Object[]> resFacilitiesAvailable(Integer facilityId);

	@Query(value = "SELECT support_id,  safe_drinking, first_aid_kit, fire_fighting, biometric_device, power_backup, grievance_register  "
			+ "	FROM public.residential_infrastructure_support where facility_id =?1 ", nativeQuery = true)
	List<Object[]> supportFacilitiesAval(Integer facilityId);

}
