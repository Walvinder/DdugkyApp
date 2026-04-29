package com.ddugky.attendance;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AttendanceRepository extends JpaRepository<AttendanceEntity, Long> {

	@Query(value = """
			SELECT distinct pd.batch_id ,pd.batch_reg_no, trade_name || '-' || trade_code || '  From [' || TO_CHAR(pd.batch_start_date::DATE, 'DD-MM-YYYY') || '  To  ' || TO_CHAR(pd.batch_end_date::DATE, 'DD-MM-YYYY') || ']' AS course, state_code FROM  
			course_registration cr, ddugky_batch_registration pd join ddugky_batch_trainer_detail bt on pd.batch_id = bt.batch_id
			left join sanction_order_details so on so.sanction_order_id = pd.sanction_order
			WHERE pd.batch_status not in ('REQ FOR BATCH TERMINATION','TERMINATED','Reject')  
			and pd.trade_code_id = cr.id and  bt.trainer_code::varchar in (select hr_id from mst_user where login_id =?1
			""", nativeQuery = true)
	List<Object[]> getOngoingBatchList(String loginId);

	@Query(value = "select coalesce(aadhar_no, 'N/A') adharno, coalesce(aadhar_image,'N/A') adhaarimage, aadhar_block_name, TO_CHAR(date_of_birth, 'DD-MM-YYYY') datebirth, aadhar_district_name, coalesce(email_id,'N/A') emailid, gender, care_of, login_id,mobile_no, candidate_name,"
			+ "			aadhar_post_office, aadhar_state_name, aadhar_location, aadhar_village_name, aadhar_pin_code, roll_no, batch_id, attachment_id"
			+ "			from (select aadhar_no, aadhar_image, aadhar_block_name, date_of_birth, aadhar_district_name, email_id, gender,  care_of, login_id,"
			+ "			mobile_no, candidate_name, aadhar_post_office, aadhar_state_name, aadhar_location, aadhar_village_name, aadhar_pin_code, bb.state_code, attachment_id"
			+ "			from (select aadhar_no, aadhar_image, aadhar_block_name, date_of_birth, aadhar_district_name, email_id, gender,  care_of, usr.login_id,"
			+ "			mobile_no, candidate_name, aadhar_post_office, aadhar_state_name, aadhar_location, aadhar_village_name, aadhar_pin_code, state_code, attachment_id"
			+ "			from mst_candidate_adhaar_details usr left join (WITH RankedAttachments AS (SELECT aadhar_image, login_id, updated_on, attachment_id,"
			+ "			ROW_NUMBER() OVER (PARTITION BY login_id  ORDER BY updated_on DESC) as rn FROM candidate_attachment WHERE aadhar_image IS NOT NULL)"
			+ "			SELECT login_id, aadhar_image, attachment_id FROM RankedAttachments WHERE rn = 1 ORDER BY login_id)aa"
			+ "			on usr.login_id = aa.login_id)bb left join mst_state cls on bb.state_code = cls.state_code)aa left join"
			+ "			(select roll_no, cbm.batch_id, candidate_id, batch_end_date from (select roll_no, batch_id, candidate_id"
			+ "			from ddugky_batch_candidate_mapping where candidate_id != '') cbm left join ddugky_batch_registration pd on cbm.batch_id = pd.batch_id)bb"
			+ "			on aa.login_id = bb.candidate_id where batch_id =?1", nativeQuery = true)
	List<Object[]> getOngoingBatchCandidateDetailsList(int batchId);

	@Query(value = "SELECT CASE WHEN CURRENT_DATE > attendance_date AND check_in != '00:00:00' THEN '00:00:00'  "
			+ "ELSE coalesce(check_in, '00:00:00') END AS check_in,   "
			+ "CASE WHEN CURRENT_DATE > attendance_date AND check_out != '00:00:00' THEN '00:00:00'  "
			+ "ELSE coalesce(check_out, '00:00:00') END AS check_out,   "
			+ "CASE WHEN CURRENT_DATE > attendance_date AND total_hours != '00:00:00' THEN '00:00:00'  "
			+ "ELSE coalesce(total_hours, '00:00:00') END AS total_hours,   "
			+ "CASE WHEN CURRENT_DATE = attendance_date AND attendance_flag = 'checkin' THEN 'checkout'  "
			+ "WHEN CURRENT_DATE > attendance_date AND check_in != '00:00:00' THEN 'checkin'   "
			+ "WHEN CURRENT_DATE = attendance_date AND attendance_flag = 'checkout' THEN 'checkout'   "
			+ "ELSE coalesce(attendance_flag, 'checkin')  END AS attendance_flag,  latitude, longitude, radius  "
			+ "from (select aa.batch_id, candidate_id, aa.latitude, aa.longitude, aa.radius  "
			+ "from(select batch_id, ii.latitude, ii.longitude, batch_start_date, batch_end_date, ii.radius "
			+ "from ddugky_batch_registration pd left join training_center_basic_info ii on ii.tc_id = pd.traning_center_id)aa  "
			+ "left join ddugky_batch_candidate_mapping cbm on aa.batch_id = cbm.batch_id  "
			+ "where current_date between batch_start_date and batch_end_date and aa.batch_id = ?1 and cbm.candidate_id = ?2 )ab  "
			+ "left join mst_ddugky_app_attendance atten on atten.candidate_id = ab.candidate_id order by attendance_date desc limit 1", nativeQuery = true)
	List<Object[]> getCandidateAttendanceCheckList(int batchId, String candidateId);
	
	@Query(value = "select latitude, longitude from training_center_basic_info where tc_id = (select traning_center_id from ddugky_batch_registration where batch_id = ?1)", nativeQuery = true)
	List<Object[]> getUserLocation(int batchId);

	@Query(value = "select * from mst_ddugky_app_attendance where batch_id = ?1 and candidate_id = ?2 and attendance_date = ?3 ", nativeQuery = true)
	AttendanceEntity getAttendanceInstance(int batchId, String candidateId, LocalDate localDateTime);

	@Query(value = "select so.aadhar_number, so.dob, so.email_id, so.gender, td.trainer_code, so.name, so.mobile, reg.batch_id, reg.batch_reg_no,  "
			+ "case when current_date = attendance_date and check_in is null then coalesce(check_in,'00:00:00')  "
			+ "when current_date = attendance_date then coalesce(check_in,'00:00:00') else '00:00:00' end as checkin,  "
			+ "case when current_date = attendance_date and check_out is null then coalesce(check_out,'00:00:00')  "
			+ "when current_date = attendance_date then coalesce(check_out,'00:00:00') else '00:00:00' end as checkout,  "
			+ "case when current_date = attendance_date and total_hours is null then coalesce(total_hours,'00:00:00')  "
			+ "when current_date = attendance_date then coalesce(total_hours,'00:00:00') else '00:00:00' end as totalhours, "
			+ "coalesce(attendance_flag, 'checkin') attendanceflag,ii.latitude, ii.longitude, coalesce(radius, 0) radius,reg.batch_start_date, "
			+ "reg.batch_end_date, reg.hr_id "
			+ "from ddugky_batch_faculty_attendance atten  "
			+ "right join ddugky_batch_registration reg on atten.batch_id = reg.batch_id "
			+ "inner join ddugky_batch_trainer_detail td on reg.batch_id = td.batch_id "
			+ "inner join training_center_basic_info ii on reg.traning_center_id = ii.tc_id "
			+ "inner join stakeholder_onboarding so on td.trainer_code = so.stakeholder_onboarding_id "
			+ "where td.trainer_code = ?1 and reg.batch_id = ?2 order by atten.created_on desc limit 1", nativeQuery = true)
	List<Object[]> getOngoingFacultyBatch(int trainerCode, int batchId);

	/*@Query(value = "select * from ddugky_batch_faculty_attendance where batch_id = ?1 and trainer_code = ?2 and attendance_date = ?3", nativeQuery = true)
	FacultyAttendanceEntity getFacultyAttendanceInstance(int batchId, int trainerCode, LocalDate localDateTime);*/
	
	@Query("FROM FacultyAttendanceEntity f WHERE f.batchId = :batchId AND f.trainerCode = :trainerCode AND f.attendanceDate = :attendanceDate")
	FacultyAttendanceEntity getFacultyAttendanceInstance(@Param("batchId") int batchId,@Param("trainerCode") int trainerCode,@Param("attendanceDate") LocalDate attendanceDate);

	
	@Query(value = "select exists(select 1 from all_employee_attendance where org_emp_code = ?1)", nativeQuery = true)
	boolean checkCandidateAebasIdExist(String candidateId);


}
