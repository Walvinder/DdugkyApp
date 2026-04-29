package com.ddugky.residentialFacilities;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.trainingCenter.entity.TrainingCenterEntity;

import jakarta.transaction.Transactional;

public interface ResidentialFacilitiesRepository extends JpaRepository<TrainingCenterEntity, Long> {

	@Query(value = "select state_code, state_name from mst_state order by state_name asc", nativeQuery = true)
	public List<Object[]> getStateList();

	//@Query(value = "select district_code, district_name from mst_district  where state_code = ?1 order by district_name asc", nativeQuery = true)
	//public List<Object[]> getDistrictList(String stateCode);
	
	@Query(value = "select nrlm.district_code, nrlm.district_name, lgd.district_code as lgd_district_code from mst_district nrlm "
			+ "left join lgd_district lgd on nrlm.district_code = lgd.nrlm_district_code where left(nrlm.district_code, 2) = ?1 order by district_name asc", nativeQuery = true)
	public List<Object[]> getDistrictList(String stateCode);

	@Query(value = "select block_code, block_name from mst_block  where district_code = ?1 order by block_name asc", nativeQuery = true)
	public List<Object[]> getBlockList(String districtCode);

	@Query(value = "SELECT grampanchayat_code, grampanchayat_name FROM mst_grampanchayat WHERE left(grampanchayat_code, 7) = ?1 order by grampanchayat_name asc;", nativeQuery = true)
	public List<Object[]> getGPList(String blockCode);

	@Query(value = "SELECT village_code, village_name FROM mst_village where left(village_code, 10) = ?1 order by village_name asc", nativeQuery = true)
	public List<Object[]> getVillageList(String gpCode);

	@Query(value = "select tc.sanction_order, tc.id, training_center_name, training_center_building_no||' '||training_center_street1 ||' '|| training_center_street2 ||' '|| training_center_city ||' '|| training_center_pincode as address, "
			+ "district_name, state_name, ms.state_code from training_centers tc left join mst_district dist using(district_code) "
			+ "left join mst_state ms on ms.state_code = left(tc.district_code, 2) where tc.org_id = ?1 order by id asc", nativeQuery = true)
	public List<Object[]> getResidentialFacilities(String orgId, String loginId );

	@Query(value = "select tc.sanction_order, tc.id, training_center_name, training_center_building_no||' '||training_center_street1 ||' '|| training_center_street2 ||' '|| training_center_city ||' '|| training_center_pincode as address, district_name, rf.rf_status, state_name, ms.state_code, res_facility_id, coalesce(rf.total_rf_capacity::numeric, 0) total_capacity, rf.residential_type from training_centers tc "
			+ "join mst_district dist using(district_code) left join mst_state ms on ms.state_code = left(tc.district_code, 2) left join residential_facility rf on tc.id = rf.training_centre where tc.org_id = ?1  and rf.rf_status = 'OS' order by id asc", nativeQuery = true)
	public List<Object[]> getResidentialFacilitiesQteamVerificationList(String orgId);

	@Query(value = "select tc.sanction_order, tc.id, training_center_name, training_center_building_no||' '||training_center_street1 ||' '|| training_center_street2 ||' '|| training_center_city ||' '|| training_center_pincode as address, district_name, rf.rf_status, ms.state_name, ms.state_code, res_facility_id, coalesce(rf.total_rf_capacity::numeric, 0) total_capacity, COALESCE(rf.latitude, '0') latitude, COALESCE(rf.longitude, '0') longitude, COALESCE(rf.radius, 0) radius , rf.residential_type from training_centers tc  "
			+ "join mst_district dist using(district_code) left join mst_state ms on ms.state_code = left(tc.district_code, 2) left join residential_facility rf on tc.id = rf.training_centre  "
			+ "left join sanction_order_details so on so.sanction_order_id = tc.sanction_order where rf.rf_status = 'QS' and so.state_code = (select entity_code from mst_user  where login_id = ?1) order by id asc", nativeQuery = true)
	public List<Object[]> getResidentialFacilitiesSRLMVerificationList(String loginId);

	@Query(value = "select res_facility_id, rf.sanction_order, scheme_name, residential_type, tc.training_center_name, rf.training_centre, rf.residential_center_location, "
			+ "rf.house_no, rf.street_no1, rf.street_no2, rf.land_mark, rf.state_code, ms.state_name, rf.district_code, md.district_name, rf.block_code, mb.block_name, "
			+ "rf.gp_code, gp.grampanchayat_name, rf.village_code, vill.village_name, rf.police_station, rf.email, rf.mobile, rf.pincode, rf.residential_facility_phone_no, "
			+ "rf.residential_facility_name, rf.type_of_area, rf.latitude, rf.longitude,rf.geo_address, rf.category_of_tc, rf.dist_bus_stand, rf.dist_auto_stand, "
			+ "rf.dist_rail_stand, rf.dist_from_tc, rf.ward_name, rf.ward_gender, rf.ward_employee_id, rf.ward_email, rf.ward_mobile, rf.pick_up_drop, rf.ward_address, "
			+ "rf.emp_letter_file, rf.police_verification_file, prusd.ulbname, ulbs.wardname_english as prwardname from residential_facility rf "
			+ "left join training_centers tc on tc.id = rf.training_centre "
			+ "left join mst_state ms using(state_code) "
			+ "left join mst_district md on md.district_code= rf.district_code "
			+ "left join mst_block mb on mb.block_code = rf.block_code "
			+ "left join mst_grampanchayat gp on gp.grampanchayat_code = rf.gp_code "
			+ "left join mst_village vill on vill.village_code = rf.village_code "
			+ "left join ulb_state_data prusd on prusd.ulbcode = rf.ulb_code "
			+ "left join urban_local_bodies_coverage_details ulbs on ulbs.wardcode = rf.ward_code "
			+ "where training_centre = ?1 and rf.sanction_order = ?2 and rf.res_facility_id = ?3", nativeQuery = true)
	public List<Object[]> getRfBasicInformationDetailsList(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select ri.facility_id, ri.ownership,ri.building_area,ri.roof, ri.plastering, ri.emp_letter_file,ri.building_plan, "
			+ "ri.photos_building,ri.photos_walls, rc.leakages, rc.conformance_ddu,rc.protection_stairs,rc.circulating_area,rc.corridor, "
			+ "rc.securing_wires_done, rc.switch_boards_panel_boards,rc.hostel_name_board,rc.student_entitlement_board,rc.contact_detail_important_people, "
			+ "rc.basic_information_board,rc.food_specification_board,rc.open_space_area,rc.leakages_proof,rc.conformance_ddu_proof,rc.protection_stairs_proof, "
			+ "rc.circulating_area_proof,rc.corridor_proof,rc.securing_wires_done_proof,rc.switch_boards_panel_boards_proof,rc.hostel_name_board_proof, "
			+ "rc.student_entitlement_board_proof,rc.contact_detail_important_peopleproof,rc.basic_information_boardproof,rc.food_specification_boardproof, infrastructure_id, conformance_id "
			+ "from residential_infrastructure ri left join residential_conformance rc using (facility_id) where rc.training_centre = ?1 and rc.sanction_order = ?2 and rc.facility_id = ?3", nativeQuery = true)
	public List<Object[]> getRfInfraDetailsAndComliance(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select living_area_id, facility_id, training_centre, sanction_order, room_number, roof_type, false_ceiling, "
			+ "ceiling_height, length, width, area, window_area, air_conditioning, cot, mattress, bed_sheet, storage, info_board,  "
			+ "lights, fans, type_of_roof_file_path, false_ceiling_file_path, ceiling_height_file_path, area_file_path, window_area_file_path, "
			+ "air_conditioning_file_path, cot_file_path, mattress_file_path, bed_sheet_file_path, storage_file_path, info_board_file_path, "
			+ "lights_file_path, fans_file_path, students_permitted from residential_living_area where training_centre=?1 and sanction_order =?2 and room_number = ?3 and facility_id = ?4", nativeQuery = true)
	public List<Object[]> getRfLivingAreaInformationDetails(int tcId, String sanctionOrder, int roomNo, Integer facilityId);

	@Query(value = "select living_area_id, room_number, COALESCE(length,0) length, coalesce(width,0) width, coalesce(area,0) area,  coalesce(rf_room_capacity::numeric,0) capacity "
			+ "from residential_living_area rla where rla.training_centre=?1 and rla.sanction_order =?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> livingAreaInformationListView(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select res_toilet_id, facility_id, type, lights, flooring, running_water, proof_floor, proof_light, running_water_file from residential_toilet_detail where res_toilet_id =?1", nativeQuery = true)
	public List<Object[]> getRfToiletRoomInformationList(int rfToiletId);

	@Query(value = "select res_toilet_id,  type, lights, flooring  from residential_toilet_detail where training_centre =?1 and sanction_order =?2 and facility_id = ?3 and type = ?4", nativeQuery = true)
	public List<Object[]> rfToiletRoomListView(int tcId, String sanctionOrder, Integer facilityId, String toiletType);
	
	@Query(value = "select res_toilet_id,  type, lights, flooring  from residential_toilet_detail where training_centre =?1 and sanction_order =?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> rfToiletListView(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select non_living_id, prepared_food, COALESCE(kitchen_length,0) kitchenlength, COALESCE(kitchen_width,0) kitchenwidth, COALESCE(kitchen_area,0) kitchenarea, "
			+ "separate_areas, COALESCE(no_of_seats,0) seatcount, wash_area, tv_available, COALESCE(dining_length,0) dininglength, COALESCE(dining_width,0) diningwidth, COALESCE(dining_area,0)diningarea,COALESCE(recreation_length,0)recreationlength, COALESCE(recreation_width,0)recreationwidth, COALESCE(recreation_area,0)recreationarea,  "
			+ "reception_area, prepared_food_file, reception_area_file, COALESCE(dining_recreation_length,0)drlength, COALESCE(dining_recreation_width,0)drwidth,  "
			+ "COALESCE(dining_recreation_area,0)drarea,dining_area_file, recreation_area_file, dining_recreation_area_file "
			+ "from residential_non_living where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> getRfNonLivingAreaInformationList(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select indoor_id, indore_game_name, indore_game_file from residential_indoor_games where training_centre =?1 and sanction_order =?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> getRfIndoorGameDetailsList(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select indoor_id, indore_game_name from residential_indoor_games where training_centre =?1 and sanction_order =?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> getRfIndoorGameListView(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select hostel_id, hostels_separated, warden_caretaker_male, warden_caretaker_female, security_guards, male_doctor, female_doctor, "
			+ "hostels_separated_file, warden_caretaker_male_file, warden_caretaker_female_file, security_guards_file, male_doctor_file, female_doctor_file "
			+ "from residential_hostel_facility where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> getResidentialFacilitiesAvailableList(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value = "select support_id, safe_drinking, first_aid_kit, fire_fighting, biometric_device, power_backup, grievance_register, "
			+ "power_backup_file, safe_drinking_file, first_aid_kit_file, fire_fighting_file, biometric_device_file, grievance_register_file "
			+ "from residential_infrastructure_support where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3", nativeQuery = true)
	public List<Object[]> getRFSupportFacilitiesAvailableList(int tcId, String sanctionOrder, Integer facilityId);

	@Query(value="select * from  "
			+ "(select COALESCE(sum(saction_status),0) secone from residential_facility where training_centre = ?1 and sanction_order = ?2 and res_facility_id = ?3)aa "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) sectwo from residential_conformance where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)bb "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) secthired from residential_living_area where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)cc "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) secfore from residential_toilet_detail where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)dd "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) secfive from residential_non_living where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)ee "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) secsix from residential_indoor_games where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)ff "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) secseven from residential_hostel_facility where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)gg "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) seceight from residential_infrastructure_support where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)hh "
			+ "cross join "
			+ "(select COALESCE(sum(saction_status),0) secnine from residential_toilet_washroom where training_centre = ?1 and sanction_order = ?2 and facility_id = ?3)jj ", nativeQuery = true)
	public List<Object[]> getRfSectionCompletionList(int tcId, String sanctionOrder, Integer facilityId);

	@Transactional
	@Modifying
	@Query(value="update residential_facility set rf_status = 'OS' where training_centre =?1 and sanction_order =?2 and res_facility_id = ?3", nativeQuery = true)
	public void updateResidentialFacilitiesSubmissionStatus(int trainingCenterId, String sanctionOrder, Integer facilityId);

	@Transactional
	@Modifying
	@Query(value="update residential_facility set rf_status = 'QM' where training_centre =?1 and sanction_order =?2 and res_facility_id = ?3", nativeQuery = true)
	public void updateResidentialFacilitiesModifyStatus(int trainingCenterId, String sanctionOrder, Integer facilityId);

	@Transactional
	@Modifying
	@Query(value="update residential_facility set rf_status = 'QS' where training_centre =?1 and sanction_order =?2 and res_facility_id = ?3", nativeQuery = true)
	public void updateResidentialFacilitiesQteamSubmissionStatus(int trainingCenterId, String sanctionOrder, Integer facilityId);

	@Transactional
	@Modifying
	@Query(value="update residential_facility set rf_status = 'SM' where training_centre =?1 and sanction_order =?2 and res_facility_id = ?3", nativeQuery = true)
	public void updateResidentialFacilitiesSrlmModifyStatus(int trainingCenterId, String sanctionOrder, Integer facilityId);

	@Transactional
	@Modifying
	@Query(value="update residential_facility set rf_status = 'SS' where training_centre =?1 and sanction_order =?2 and res_facility_id = ?3", nativeQuery = true)
	public void updateResidentialFacilitiesSrlmSubmissionStatus(int trainingCenterId, String sanctionOrder, Integer facilityId);

	@Query(value = "select exists (select 1 from residential_facility where training_centre = ?1 and sanction_order = ?2)", nativeQuery = true)
	public boolean getFacilityInstance(int trainingCenterId, String sanctionOrderNo);

	@Query(value = "select tc.sanction_order, id, training_center_name, COALESCE(res_facility_id, 0) facility_id, rf.rf_status, basic_info_remark, qteam.infra_compliance_remark, "
			+ "qteam.living_area_info_remark, qteam.toilet_remark, qteam.non_living_area_remark, qteam.indoor_game_remark, qteam.rf_available_remark, qteam.support_facility_available_remark "
			+ "from training_centers tc left join residential_facility rf on tc.id = rf.training_centre left join residential_qteam_verification qteam on tc.id=qteam.tc_id "
			+ "where rf.training_centre= ?1 and rf.sanction_order = ?2 and (rf_status in ('QM','SM') OR rf_status is null) order by res_facility_id", nativeQuery = true)
	public List<Object[]> getResidentialFacilityList(int trainingCenterId, String sanctionOrder);

	@Query(value = "select toiletcount, washroomcount, toiletwashroomcount from  "
			+ "(select count(*) toiletcount from residential_toilet_detail  where training_centre = ?1 and sanction_order = ?2 and facility_id =?3 and type = 'Toilet')ab "
			+ "cross join "
			+ "(select count(*) washroomcount from residential_toilet_detail  where training_centre = ?1 and sanction_order = ?2 and  facility_id = ?3 and type = 'Bathroom')cd "
			+ "cross join "
			+ "(select count(*) toiletwashroomcount from residential_toilet_detail  where training_centre = ?1 and sanction_order = ?2  and facility_id = ?3 and type = 'Toilet Cum Bathroom')ef", nativeQuery = true)
	public List<Object[]> getToiletCountList(int trainingCenterId, String sanctionOrder, Integer facilityId);

	@Query(value = "select rf_toilet_id, urinal, washbasin, overhead_tank, urinal_file, washbasin_file, overhead_tank_file "
			+ "from residential_toilet_washroom where facility_id =?1 and training_centre =?2  and sanction_order =?3 ", nativeQuery = true)
	public List<Object[]> getToiletWashbasinList(Integer facilityId, int trainingCenterId, String sanctionOrder);

	@Query(value = "SELECT CASE WHEN light_check='PASS' AND fan_check='PASS' THEN final_allowed_candidates ELSE 0 END  FROM  "
			+ "(SELECT round(area / 25) candidate_capacity_by_area, "
			+ "CASE WHEN air_conditioning='No' THEN CASE WHEN  ROUND(area * 10 / 100, 2) >= window_area THEN ROUND((ROUND(window_area / 0.10, 2))/25) ELSE round(area / 25) END END candidate_capacity_by_ventilation_area, "
			+ "CASE WHEN lights >= CEIL(area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check, "
			+ "CASE WHEN cast(cot AS integer) >= (round(area / 25) )  THEN (round(area / 25) ) ELSE cast(cot AS integer)  END cot,"
			+ "CASE WHEN cast(mattress AS integer) >= (round(area / 25) )  THEN (round(area / 25) ) ELSE cast(mattress AS integer)  END mattress,"
			+ "CASE WHEN cast(bed_sheet AS integer) >= (round(area / 25) )  THEN (round(area / 25) ) ELSE cast(bed_sheet AS integer)  END bed_sheet,"
			+ "LEAST(round(area / 25), "
			+ "CASE WHEN air_conditioning='No' THEN CASE WHEN  ROUND(area * 10 / 100, 2) >= window_area THEN ROUND((ROUND(window_area / 0.10, 2))/25) ELSE round(area / 25) END END , "
			+ "CASE WHEN cast(cot AS integer) >= (round(area / 25) )  THEN (round(area / 25) ) ELSE cast(cot AS integer)  END , "
			+ "CASE WHEN cast(mattress AS integer) >= (round(area / 25) )  THEN (round(area / 25) ) ELSE cast(mattress AS integer)  END, "
			+ "CASE WHEN cast(bed_sheet AS integer) >= (round(area / 25) )  THEN (round(area / 25) ) ELSE cast(bed_sheet AS integer)  END "
			+ ") AS final_allowed_candidates FROM residential_living_area where   sanction_order = ?1  AND room_number = ?2    and facility_id =?3)s", nativeQuery = true)
	public int getTotalCapacity(String sanctionOrder, int roomNumber, Integer facilityId);
	
	
	@Query(value = "select LEAST(Toilet,Bathroom,(case when separate_areas_no is not null then separate_areas_no  end ), "
			+ "(case when separate_areas_no is  null then separate_areas_yes  end ), "
			+ "(case when separate_areas_no is  null then separate_areas_yes_1  end ), "
			+ "urinal,washbasin,(select sum(rf_room_capacity) from residential_living_area WHERE   sanction_order = ?1  AND facility_id =?2)) as capacity  "
			+ "from (select * from  (select CASE WHEN separate_areas='No' THEN CASE WHEN  dining_recreation_area  >= 175 THEN ROUND(ROUND(dining_recreation_area / 4, 2)) ELSE 0 END END separate_areas_no,	"
			+ "CASE WHEN separate_areas='Yes' THEN CASE WHEN  dining_area  >= 100 THEN ROUND(ROUND(dining_area / 2.3, 2)) ELSE 0 END END separate_areas_yes , "
			+ "CASE WHEN separate_areas='Yes' THEN CASE WHEN  recreation_area  >= 120 THEN ROUND(ROUND(recreation_area / 3.3, 2)) ELSE 0 END END separate_areas_yes_1 "
			+ "from residential_non_living  WHERE   sanction_order = ?1  AND facility_id =?2)s  "
			+ "cross join(select facility_id ,(count(*) filter (where type='Bathroom'))*10 + (count(*) filter (where type='Toilet Cum Bathroom'))*12 Bathroom, "
			+ "(count(*) filter (where type='Toilet'))*10 + (count(*) filter (where type='Toilet Cum Bathroom'))*12  Toilet from residential_toilet_detail  WHERE   sanction_order = ?1  AND facility_id =?2  group by facility_id)ss "
			+ "cross join(select facility_id , (urinal*20) urinal, (washbasin*15) washbasin from residential_toilet_washroom  WHERE   sanction_order = ?1  AND facility_id =?2 )dd)s", nativeQuery = true)
	public int getRfMaleFinalCapacity(String sanctionOrder, Integer facilityId);
	
	@Query(value = "select LEAST(Toilet,Bathroom,(case when separate_areas_no is not null then separate_areas_no  end ), "
			+ "(case when separate_areas_no is  null then separate_areas_yes  end ), "
			+ "(case when separate_areas_no is  null then separate_areas_yes_1  end ), "
			+ "washbasin,(select sum(rf_room_capacity) from residential_living_area WHERE   sanction_order = ?1  AND facility_id =?2)) as capacity  "
			+ "from (select * from  (select CASE WHEN separate_areas='No' THEN CASE WHEN  dining_recreation_area  >= 175 THEN ROUND(ROUND(dining_recreation_area / 4, 2)) ELSE 0 END END separate_areas_no,	"
			+ "CASE WHEN separate_areas='Yes' THEN CASE WHEN  dining_area  >= 100 THEN ROUND(ROUND(dining_area / 2.3, 2)) ELSE 0 END END separate_areas_yes , "
			+ "CASE WHEN separate_areas='Yes' THEN CASE WHEN  recreation_area  >= 120 THEN ROUND(ROUND(recreation_area / 3.3, 2)) ELSE 0 END END separate_areas_yes_1 "
			+ "from residential_non_living  WHERE   sanction_order = ?1  AND facility_id =?2)s  "
			+ "cross join(select facility_id ,(count(*) filter (where type='Bathroom'))*10 + (count(*) filter (where type='Toilet Cum Bathroom'))*12 Bathroom, "
			+ "(count(*) filter (where type='Toilet'))*10 + (count(*) filter (where type='Toilet Cum Bathroom'))*12  Toilet from residential_toilet_detail  WHERE   sanction_order = ?1  AND facility_id =?2  group by facility_id)ss "
			+ "cross join(select facility_id , (urinal*20) urinal, (washbasin*15) washbasin from residential_toilet_washroom  WHERE   sanction_order = ?1  AND facility_id =?2 )dd)s", nativeQuery = true)
	public int getRfFemaleFinalCapacity(String sanctionOrder, Integer facilityId);

	@Transactional
	@Modifying
	@Query(value="update residential_facility set total_rf_capacity =?4  where training_centre =?1 and sanction_order =?2 and res_facility_id = ?3", nativeQuery = true)
	public void updateFinalCapacity(int trainingCenterId, String sanctionOrder, Integer facilityId, int finalCapacity);

	@Query(value = "select ulbcode, ulbname from public.ulb_state_data  where districtcode =?1", nativeQuery = true)
	public List<Object[]> getUlbList(String lgdDistrictCode);

	@Query(value = "select wardcode, wardname_english from public.urban_local_bodies_coverage_details where localbodycode =?1", nativeQuery = true)
	public List<Object[]> getUlbWardList(String ulbCode);

	@Query(value = "select residential_type from residential_facility where training_centre= ?1 and sanction_order = ?2 and res_facility_id = ?3", nativeQuery =  true)
	public String getResidentialType(int trainingCenterId, String sanctionOrder, Integer facilityId);

}
