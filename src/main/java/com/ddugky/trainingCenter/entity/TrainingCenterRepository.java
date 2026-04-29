package com.ddugky.trainingCenter.entity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.transaction.Transactional;

public interface TrainingCenterRepository extends JpaRepository<TrainingCenterEntity, Long> {

	@Query(value="select tc.sanction_order, tc.id, training_center_name, training_center_building_no||' '||training_center_street1 ||' '|| training_center_street2 ||' '|| training_center_city ||' '|| training_center_pincode as address, district_name, tc_status, tc_info_remark,tc_infra_remark,tc_academic_remark,tc_toilet_remark,"   
			+ " tc_desc_other_area_remark, tc_learning_material_remark,tc_gd_remark,tc_ec_wiring_remark,tc_signage_info_remark,tc_ip_enable_remark, "
			+ " tc_common_equipment_remark, tc_support_infra_remark, tc_standard_form_remark from training_centers tc join mst_district dist using(district_code) left join training_center_qteam_verification qteam on tc.id=qteam.tc_id where tc.org_id = ?1 and tc_status  in ('OS','QM','SM')  order by id asc", nativeQuery = true)
	List<Object[]> getTrainingCenters(String orgId, String loginId);
	
	@Query(value="select tc.sanction_order, tc.id, training_center_name, training_center_building_no||' '||training_center_street1 ||' '|| training_center_street2 ||' '|| training_center_city ||' '|| training_center_pincode as address, district_name, tc_status, "
			+ " least (COALESCE(final_capacity,0),COALESCE(tc_total_capacity,0)) total_capacity, COALESCE(tc_male_capacity,0) male_capacity, COALESCE(tc_female_capacity,0) female_capacity from training_centers tc  "
			+ " left join mst_district dist using(district_code) where tc.org_id = ?1 and tc_status = 'OSA' order by id asc", nativeQuery = true)
	List<Object[]> getTrainingCentersQTeamVerification(String orgId, String loginId);
	
	@Query(value="select tc.sanction_order, tc.id, training_center_name, training_center_building_no||' '||training_center_street1 ||' '|| training_center_street2 ||' '|| training_center_city ||' '|| training_center_pincode as address, district_name, tc_status,   "
			+ "least (COALESCE(final_capacity,0),COALESCE(tc_total_capacity,0)) total_capacity, COALESCE(tc_male_capacity,0) male_capacity, COALESCE(tc_female_capacity,0) female_capacity, "
			+ "COALESCE(tcbi.latitude, '0') letitude, COALESCE(tcbi.longitude, '0') longitude, COALESCE(tcbi.radius, 0) radius from training_centers tc "
			+ "left join training_center_basic_info tcbi on tcbi.tc_id = tc.id "
			+ "left join mst_district dist using(district_code)  "
			+ "left join sanction_order_details so on so.sanction_order_id = tc.sanction_order  "
			+ "where tc_status = 'QS' and so.state_code = (select entity_code from mst_user  where login_id = ?1) order by id asc", nativeQuery = true)
	List<Object[]> getTrainingCentersQTeamVerificationSRLM(String loginId, String orgId);
	
	@Query(value="select * from (SELECT scheme,pr.project_id, sanction_order, left(district_code,2) as state_code,district_code,type_of_training_center, "
			+ "  training_center_name, training_center_nature, training_center_special_area as type_of_area, training_center_address_type, training_center_building_no, "
			+ " training_center_street1, training_center_street2, training_center_city, training_center_pincode, training_center_parliamentary_constituency, "
			+ " training_center_assembly_constituency, centre_incharge, mobile_no, email, ownership_of_building, roof_of_the_building, id  "
			+ " from(select * FROM public.training_centers where id= ?1 )train_ctr  "
			+ " inner join (select project_id, sanction_order_id sanction_order from sanction_order_details)sndtl using(sanction_order)  "
			+ " inner join (select scheme, project_id from project_registration)pr on sndtl.project_id::integer = pr.project_id)dtl  "
			+ " left join(select state_code,state_name from mst_state)st using(state_code) "
			+ " left join(select district_code,district_name from mst_district)dt using(district_code)", nativeQuery = true)
	List<Object[]> getTrainingCenterDtl(int tcId, String sanctionOrder);


	@Query(value="select tc_toilet_washbasin_id, male_toilet, male_toilet_proof, male_toilet_signage_proof, "
			+ " male_urinals, male_urinals_image, male_wash_basin, male_wash_basin_image, female_toilet, female_toilet_proof, "
			+ " female_toilet_signage_proof, female_wash_basin, female_wash_basin_image, overhead_tanks, "
			+ " overhead_tanks_image, flooring_type, flooring_type_image "
			+ " from training_center_toilets_wash_basin where tc_id = ?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getTcToiletWashBasinList(int tcId, String sanctionOrder);
	
	@Query(value="select tc_desc_other_areas_id, corridor_no, length, width, areas, lights, fans, proof_image, circulation_area, circulation_area_image, "
			+ " open_space, open_space_image, parking_space, parking_space_image "
			+ " from training_center_description_other_areas where tc_id = ?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getDescriptionAreaList(int tcId, String sectionOrder);
	
	@Query(value="select tc_general_id, sign_leakages, sign_leakages_image, stairs_protection, stairs_protection_image,"
			+ " ddu_conformance, center_safety "
			+ " from training_center_general_details where tc_id = ?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getGeneralDetailsList(int tcId, String sectionOrder);

	@Query(value="select tc_ec_wire_id, wire_security, wire_security_image, switch_board, switch_board_image from training_center_electric_wire_details where tc_id =?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getElectricalWiringStandardList(int tcId, String sectionOrder);

	@Query(value="select tc_sign_info_id, tc_name_board, tc_name_board_image, activity_achievment_board, activity_achievment_board_image,"
			+ " student_entitlement_responsibility_board, student_entitlement_responsibility_board_image, contact_detail_imp_people,"
			+ " contact_detail_imp_people_image, basic_info_board, basic_info_board_image, code_conduct_board, code_conduct_board_image,"
			+ " student_attendance_entitlement_board, student_attendance_entitlement_board_image "
			+ " from training_center_signages_info_boards where tc_id = ?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getSignagesAndInfoBoardDetailsList(int tcId, String sectionOrder);

	@Query(value="select tc_ip_enabled_camera_id, central_monitor, central_monitor_file, cctv_conformance, cctv_conformance_file, "
			+ " cctv_storage, cctv_storage_file,dvr_static_ip, dvr_static_ip_file, ip_enabled, resolution, video_stream, "
			+ " remote_access_browser, simultaneous_access, supported_protocols, color_video_audio, storage_facility "
			+ " from training_center_ip_enabled_camera where tc_id = ?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getIpEnabledcameraDetailsList(int tcId, String sectionOrder);

	@Query(value ="select tc_common_equipment_id, ec_power_backup, ec_power_backup_image, biometric_device_install, biometric_device_install_image, "
			+ " cctv_monitor_install, cctv_monitor_install_image, document_storage_securing, document_storage_securing_image, "
			+ " printer_scanner, printer_scanner_image, digital_camera, digital_camera_image, grievance_register, "
			+ " grievance_register_image, minimum_equipment, minimum_equipment_image,direction_boards, direction_boards_image "
			+ " from training_center_common_equipment where tc_id =?1  and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getCommonEquipmentList(int tcId, String sectionOrder);

	@Query(value="select drinking_water, drinking_water_image, fire_fighting_equipment, fire_fighting_equipment_image, "
			+ " first_aid_kit, first_aid_kit_image, tc_suprt_infra_id "
			+ " from training_center_availability_support_infra where tc_id = ?1 and sanction_order =?2 ", nativeQuery = true)
	List<Object[]> getAvailabilitySupportInfraList(int tcId, String sectionOrder);

	@Query(value="select tc_academic_area_details_id, room_type, lan_enabled_computers, lan_enabled_computers_attachment, internet_connection, internet_connection_attachment, "
			+ " typing_tutor_computers, typing_tutor_computers_attachment, tablets, tablets_attachment, office_table, office_table_attachment, office_chair, office_chair_attachment, "
			+ " office_computer_table, office_computer_table_attachment, domain_related_equipment, domain_related_equipment_attachment, storage_securing_document, storage_securing_document_attachment, "
			+ " roof_type, roof_type_attachment, false_ceiling, false_ceiling_attachment, ceiling_height, ceiling_height_attachment, ventilation_area, ventilation_area_attachment, "
			+ " sound_level_specifications, sound_level, sound_level_attachment, center_sound_proofed, center_sound_proofed_attachment, room_info_board, room_info_board_attachment, "
			+ " internal_signage, internal_signage_attachment,audio_camera, audio_camera_attachment,"
			+ " printer_scanner, printer_scanner_attachment, digital_camera, digital_camera_attachment, digital_projector, digital_projector_attachment, candidates_chair, candidates_chair_attachment, "
			+ " trainers_chair, trainers_chair_attachment, trainers_table, trainers_table_attachment, writing_board, writing_board_attachment, lights, lights_attachment, fans, fans_attachment, "
			+ " electrical_power_backup, electrical_power_backup_attachment, room_photograph, room_photograph_attachment,air_conditioning_room, air_conditioning_room_attachment "
			+ " from training_center_academic_area_details where tc_id =?1 and room_no = ?2 and room_type = ?3 and sanction_order = ?4 ", nativeQuery = true)
	List<Object[]> getAcademicRoomDetails(int tcId, int roomNo, String roomType, String sanctionOrder);

	@Query(value="select tc_id, sanction_order, room_no, room_type, room_length, room_width, room_area, max_permissible_candidates "
			+ " from training_center_academic_area_Details where tc_id = ?1 and sanction_order = ?2 ", nativeQuery = true)
	List<Object[]> getTrainingCenterAcademicAreaList(int tcId, String sanctionOrder);

	@Query(value=" SELECT * FROM   "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS ip  "
			+ "     FROM training_center_ip_enabled_camera   "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) aa  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS wire  "
			+ "     FROM training_center_electric_wire_details  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) bb  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS gd  "
			+ "     FROM training_center_general_details  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) cc  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS sign  "
			+ "     FROM training_center_signages_info_boards  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) dd  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS ec  "
			+ "     FROM training_center_common_equipment  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) ee  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS bi  "
			+ "     FROM training_center_basic_info  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) ff  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS asi  "
			+ "     FROM training_center_availability_support_infra  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) gg  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS doa  "
			+ "     FROM training_center_description_other_areas  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) hh  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS twb  "
			+ "     FROM training_center_toilets_wash_basin  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2) ii  "
			+ " CROSS JOIN  "
			+ "    (SELECT COALESCE(SUM(section_no), 0) AS aad  "
			+ "     FROM training_center_academic_area_Details  "
			+ "     WHERE tc_id = ?1 AND sanction_order = ?2  "
			+ "     LIMIT 1) jj"
			, nativeQuery = true)
	List<Object[]> getSectionCompletionList(int tcId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_status = 'OSA' where id =?1 and sanction_order =?2 ", nativeQuery = true)
	void updateTrainingCenterSubmissionStatus(int tcId, String sanctionOrder);

	@Query(value="select room_type_id, room_type_name from training_center_room_type", nativeQuery = true)
	List<Object[]> getTrainingCentersRoomTypesList();

//	@Query(value="select tc.training_center_name, pr.scheme, st.state_name, training_center_address_type,  "
//			+ " latitude, longitude, distance_bus, distance_auto, distance_railway, tc.sanction_order, type_of_training_center, training_center_nature,  "
//			+ " training_center_special_area, training_center_building_no ||', '||training_center_street1 ||', '||training_center_street2 ||', '||training_center_city ||' - '||training_center_pincode as address,  "
//			+ " tc.center_email_id, tc.center_mobile_no,tc.landline_no, training_center_parliamentary_constituency, training_center_assembly_constituency, COALESCE(user_name, 'Incharge') user_name, tc.mobile_no, tc.email  "
//			+ " from training_centers tc left join training_center_basic_info bi on tc.id = bi.tc_id "
//			+ " left join sanction_order_details sod on sod.sanction_order_id = tc.sanction_order "
//			+ " left join project_registration pr using(project_id) "
//			+ " left join mst_state st using(state_code) "
//			+ " left join mst_user mu on mu.user_cd::varchar = tc.centre_incharge "
//			+ " where tc.id = ?1 and tc.sanction_order = ?2", nativeQuery = true)
//	List<Object[]> getTrainerCenterInfoDetails(int tcId, String sanctionOrder);

	
	
	@Query(value="select tc.training_center_name, pr.scheme, st.state_name, training_center_address_type,  "
			+ " latitude, longitude, distance_bus, distance_auto, distance_railway, tc.sanction_order, type_of_training_center, training_center_nature,  "
			+ " training_center_special_area, training_center_building_no ||', '||training_center_street1 ||', '||training_center_street2 ||', '||training_center_city ||' - '||training_center_pincode as address,  "
			+ " tc.center_email_id, tc.center_mobile_no,tc.landline_no, training_center_parliamentary_constituency, training_center_assembly_constituency, COALESCE(user_name, 'Incharge') user_name, tc.mobile_no, tc.email  "
			+ " from training_centers tc left join training_center_basic_info bi on tc.id = bi.tc_id "
			+ " left join sanction_order_details sod on sod.sanction_order_id = tc.sanction_order "
			+ " left join project_registration pr using(project_id) "
			+ " left join mst_state st on st.state_code = pr.state_code "
			+ " left join mst_user mu on mu.user_cd::varchar = tc.centre_incharge "
			+ " where tc.id = ?1 and tc.sanction_order = ?2", nativeQuery = true)
	List<Object[]> getTrainerCenterInfoDetails(int tcId, String sanctionOrder);
	
	
	
	
	
	@Query(value="select profile_type, COALESCE(so.name, 'Staff') trainer, designation, 'Full Time' engagement_type, domain_type, trade_name, is_tot_certified, certification_no from trainers tr "
			+ " left join course_registration cr on cr.id::varchar = tr.assigned_course::varchar "
			+ " left join stakeholder_onboarding so on so.stakeholder_onboarding_id::varchar = tr.staff_name where tr.training_center_id =?1", nativeQuery = true)
	List<Object[]> getTrainingCenterTrainerAndOtherStaffs(int int1, String sanctionOrder);

	@Query(value = "select ownership_of_building, area, roof_of_the_building, painting, self_declaration_path, photos_building_path, building_plan_path, photos_walls_path, id  "
			+ " from training_centers where id = ?1 and sanction_order =?2", nativeQuery = true)
	List<Object[]> getTrainerCenterInfraList(int tcId, String sanctionOrder);

	@Query(value="select trade, training_center_nature, is_trades_as_perhq, training_plan, domain_curriculum, lesson_planner, "
			+ " welcome_kit, welcome_kit_proof, certifying_agency, assessment_material, cr.trade_name from training_center_materials tcm "
			+ " left join training_centers tc on tcm.training_center_id = tc.id left join course_registration cr on cr.id:: varchar = tcm.trade  where tcm.training_center_id = ?1", nativeQuery = true)
	List<Object[]> getTeachingLearningMaterialDetails(int int1, String sanctionOrder);

	@Query(value ="select sf4_1a trainingplan, sf4_1c aclp, sf4_3h jobtrainingplan, sf4_5a dailydistribution, sf4_2n studentattendance, "
			+ " sf4_2o signedform, sf4_2p dfsfwp, sf4_2u deployedstaffsummery, sf4_2v trainerprofile, sf4_2w candidateid, sf4_2x invdcandidatedossier, "
			+ " sf4_2y parentsconsentform, sf4_2z attenregcandidate, sf4_2aa attenregtrainee, sf4_4b checklistitem, sf4_3n candidateperformance, "
			+ " sf4_3o trainerperformance, sf4_2ab evaluationsummery, sf4_2ac calcrecord, sf4_2ad trainingCertificate, sf4_2ae certdisbrecd,  "
			+ " sf4_2af equiplist, sf4_2ag accommofacilities, sf5_1a dailyfailitenrept, sf5_1b days15summ, sf5_2a tcinspec, sf4_2ah ipenablecamera, "
			+ " assessment_certification, letter_tosrlm, letter_fromsrlm, on_field_registration, aptitude_test, counselling_content, application_form, sf4_3c enrollcandidate, "
			+ " sf4_3d batchfreezcandidate from training_center_standard_forms where training_center_id =?1", nativeQuery = true)
	List<Object[]> getTrainingCenterStandardFormList(int tcId, String sanctionOrder);

	@Query(value = "select least(total_tc_capacity::integer, roomCapacity::integer) finalcapacity, total_tc_capacity, male_capacity, female_capacity, roomCapacity::integer   "
			+ "from (SELECT (male_capacity + female_capacity) total_tc_capacity, male_capacity, female_capacity  "
			+ "from (SELECT LEAST(CASE WHEN male_toilet < 1 THEN 0 ELSE  "
			+ "CASE WHEN male_toilet >= 1 AND male_toilet < 2 THEN 20 ELSE  "
			+ "CASE WHEN male_toilet >= 2 AND male_toilet < 3 THEN 75 ELSE  "
			+ "CASE WHEN male_toilet = 3 THEN 150 ELSE  "
			+ "CASE WHEN male_toilet > 3 THEN (150 + (male_toilet - 3) * 50) END END END END END,  "
			+ "CASE WHEN male_urinals < 1 THEN 0 ELSE	  "
			+ "CASE WHEN male_urinals >= 1 AND male_urinals < 2 THEN 50 ELSE  "
			+ "CASE WHEN male_urinals >= 2 AND male_urinals < 3 THEN 125 ELSE  "
			+ "CASE WHEN male_urinals = 3 THEN 150 ELSE  "
			+ "CASE WHEN male_urinals > 3 THEN (150 + (male_urinals - 3) * 50) END END END END END,  "
			+ "CASE WHEN male_wash_basin < 1 THEN 0 ELSE  "
			+ "CASE WHEN male_wash_basin = 1 THEN 20 ELSE  "
			+ "CASE WHEN male_wash_basin = 2 THEN 50 ELSE  "
			+ "CASE WHEN male_wash_basin = 3 THEN 75 ELSE  "
			+ "CASE WHEN male_wash_basin = 4 THEN 125 ELSE  "
			+ "CASE WHEN male_wash_basin = 5 THEN 150 ELSE  "
			+ "CASE WHEN male_wash_basin > 5 THEN (150 + (male_wash_basin - 5) * 50) END END END END END END END) as male_capacity,  "
			+ "LEAST(CASE WHEN female_toilet < 1 THEN 0 ELSE  "
			+ "CASE WHEN female_toilet >= 1 AND female_toilet < 3 THEN 15 ELSE  "
			+ "CASE WHEN female_toilet >= 3 AND female_toilet < 5 THEN 45 ELSE  "
			+ "CASE WHEN female_toilet >= 5 AND female_toilet < 8 THEN 75 ELSE  "
			+ "CASE WHEN female_toilet >= 8 AND female_toilet < 11 THEN 120 ELSE  "
			+ "CASE WHEN female_toilet = 11 THEN 165 ELSE  "
			+ "CASE WHEN female_toilet > 11 THEN (165 + (female_toilet - 11) * 15)	END END END END END END END,  "
			+ "CASE WHEN female_wash_basin < 1 THEN 0 ELSE  "
			+ "CASE WHEN female_wash_basin = 1 THEN 15 ELSE  "
			+ "CASE WHEN female_wash_basin = 2 THEN 45 ELSE  "
			+ "CASE WHEN female_wash_basin = 3 THEN 75 ELSE  "
			+ "CASE WHEN female_wash_basin = 4 THEN 120 ELSE  "
			+ "CASE WHEN female_wash_basin = 5 THEN 165 ELSE  "
			+ "CASE WHEN female_wash_basin > 5 THEN (165 + (female_wash_basin - 5) * 15) END END END END END END END) as female_capacity  "
			+ "FROM training_center_toilets_wash_basin WHERE tc_id =?1 AND sanction_order = ?2)ab)s cross join "
			+ "(select COALESCE(sum(max_permissible_candidates), 0) roomCapacity  "
			+ "from training_center_academic_area_details WHERE tc_id =?1 AND sanction_order = ?2)c", nativeQuery = true)
	public List<Object[]> getTotalCapacityOfTrainingCenter(int trainingCenterId, String sanctionOrder);
	
	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_total_capacity = ?1 where id =?2 and sanction_order =?3 ", nativeQuery = true)
	public void setTotalCapacityOfTrainingCenter(int totalCapacity, int trainingCenterId, String sanctionOrder);
	
	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_male_capacity = ?1 where id =?2 and sanction_order =?3 ", nativeQuery = true)
	public void setMaleCapacityOfTrainingCenter(int maleCapacity, int trainingCenterId, String sanctionOrder);
	
	@Transactional
	@Modifying
	@Query(value="update training_centers set tc_female_capacity=?1 where id =?2 and sanction_order =?3 ", nativeQuery = true)
	public void setFemaleTotalCapacityOfTrainingCenter(int femaleCapacity,int trainingCenterId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set final_capacity=?1 where id =?2 and sanction_order =?3 ", nativeQuery = true)
	public void setFinalCapacityOfTrainingCenter(int finalcapacity, int trainingCenterId, String sanctionOrder);
	
	@Query(value="select final_capacity from training_centers where id =?1 and sanction_order =?2", nativeQuery = true)
	public int getFinalCapacity(int trainingCenterId, String sanctionOrder);

	@Transactional
	@Modifying
	@Query(value="update training_centers set final_capacity= least(?1, ?2) where id = ?3 and sanction_order = ?4", nativeQuery = true)
	void updateFinalCapacityOfTrainingCenter(int tcCapacityBySrlm, int finalCapacity, int trainingCenterId, String sanctionOrder);
	
}
