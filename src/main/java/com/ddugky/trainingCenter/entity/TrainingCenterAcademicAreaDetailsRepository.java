package com.ddugky.trainingCenter.entity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface TrainingCenterAcademicAreaDetailsRepository
		extends JpaRepository<TrainingCenterAcademicAreaDetails, Long> {

	@Query(value = "select room_no from training_center_academic_area_Details where tc_id = ?1 and sanction_order = ?2", nativeQuery = true)
	public List<Integer> getRoomNumbers(int tcId, String sanctionOrder);

	/*@Query(value ="select case when light_check='PASS' and fan_check='PASS' then final_allowed_candidates else 0 end as maxCandidate  from  (SELECT   tc_academic_area_details_id, "
			+ "CASE  WHEN room_area >= 350 THEN 35   ELSE  "
			+ "CASE  WHEN room_area <= 200 THEN 0  ELSE CEIL(room_area / 15)  END   END AS candidate_capacity_by_area, "
			+ "CASE  WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_chairs, "
			+ "CASE  WHEN cast(tablets AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_tablets, "
			+ "CASE  WHEN cast(lan_enabled_computers AS integer) >= 35 THEN 35 ELSE cast(lan_enabled_computers AS integer)  END AS  candidate_capacity_by_computer, "
			+ "LEAST(CASE  WHEN room_area >= 350 THEN 35  ELSE  "
			+ "CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 15 END END, "
			+ "CASE WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END, "
			+ "CASE WHEN cast(tablets AS integer) >= 35 THEN 35 ELSE cast(tablets AS integer)  END, "
			+ "CASE WHEN cast(lan_enabled_computers AS integer) >= 35 THEN 35 ELSE cast(lan_enabled_computers AS integer)  END,"
			+ "CASE WHEN air_conditioning_room='No' then CASE   WHEN  room_area >= 200 THEN   ROUND((ROUND(ventilation_area / 0.12, 2))/10) ELSE 0 END END) AS final_allowed_candidates, "
			+ "CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check"
			+ "FROM training_center_academic_area_details "
			+ "WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3  and tc_id =?4)s ", nativeQuery = true)
	public int getMaxPermissibleCandidateItCumDomainLab(String sanctionOrder, int roomNo, String roomType, int tcId);
*/
	
	@Query(value ="SELECT CASE WHEN light_check = 'PASS' AND fan_check = 'PASS' THEN final_allowed_candidates ELSE 0 END AS maxCandidate  "
			+ "FROM (SELECT tc_academic_area_details_id,CASE WHEN room_area >= 350 THEN 35 ELSE CASE WHEN room_area <= 200 THEN 0  "
			+ "ELSE CEIL(room_area / 15) END END AS candidate_capacity_by_area, CASE WHEN CAST(candidates_chair AS INTEGER) >= 35 THEN 35  "
			+ "ELSE CAST(candidates_chair AS INTEGER) END AS candidate_capacity_by_chairs, CASE WHEN CAST(tablets AS INTEGER) >= 35 THEN 35  "
			+ "ELSE CAST(candidates_chair AS INTEGER)END AS candidate_capacity_by_tablets, CASE WHEN CAST(lan_enabled_computers AS INTEGER) >= 35 THEN 35  "
			+ "ELSE CAST(lan_enabled_computers AS INTEGER) END AS candidate_capacity_by_computer, LEAST(CASE WHEN room_area >= 350 THEN 35  "
			+ "ELSE CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 15 END END, CASE WHEN CAST(candidates_chair AS INTEGER) >= 35 THEN 35  "
			+ "ELSE CAST(candidates_chair AS INTEGER) END, CASE WHEN CAST(tablets AS INTEGER) >= 35 THEN 35 ELSE CAST(tablets AS INTEGER) END, "
			+ "CASE WHEN CAST(lan_enabled_computers AS INTEGER) >= 35 THEN 35 ELSE CAST(lan_enabled_computers AS INTEGER) END, "
			+ "CASE WHEN air_conditioning_room = 'No' THEN  CASE WHEN room_area >= 200 THEN ROUND((ROUND(ventilation_area / 0.12, 2)) / 10)  "
			+ "ELSE 0 END  END) AS final_allowed_candidates, CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check FROM training_center_academic_area_details WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3 AND tc_id = ?4) s", nativeQuery = true) 
				public int getMaxPermissibleCandidateItCumDomainLab(String sanctionOrder, int roomNo, String roomType, int tcId);
	
	
	@Query(value ="select case when light_check='PASS' and fan_check='PASS' then final_allowed_candidates else 0 end  from  (SELECT   tc_academic_area_details_id, CASE    WHEN room_area >= 350 THEN 35   ELSE  "
			+ "CASE  WHEN room_area <= 200 THEN 0  ELSE CEIL(room_area / 15)  END   END AS candidate_capacity_by_area, "
			+ "CASE   WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_chairs, "
			+ "CASE   WHEN cast(tablets AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_tablets, "
			+ "CASE   WHEN cast(lan_enabled_computers AS integer) >= 35 THEN 35 ELSE cast(lan_enabled_computers AS integer)  END AS  candidate_capacity_by_computer, "
			+ "LEAST(CASE  WHEN room_area >= 350 THEN 35  ELSE CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 15 END END, "
			+ "CASE WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END, "
			+ "CASE WHEN cast(tablets AS integer) >= 35 THEN 35 ELSE cast(tablets AS integer)  END, "
			+ "CASE WHEN cast(lan_enabled_computers AS integer) >= 35 THEN 35 ELSE cast(lan_enabled_computers AS integer)  END,"
			+ "CASE WHEN air_conditioning_room='No' then CASE   WHEN  room_area >= 200 THEN  ROUND((ROUND(ventilation_area / 0.12, 2))/10) ELSE 0 END END) AS final_allowed_candidates, "
			+ "CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check, "
			+ "CASE   WHEN cast(lan_enabled_computers AS integer) >= 35 THEN 35 ELSE cast(lan_enabled_computers AS integer)  END AS  candidate_capacity_by_computer "
			+ "FROM training_center_academic_area_details "
			+ "WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3  and tc_id =?4)s", nativeQuery = true)
	public int getMaxPermissibleCandidateTheoryCumITLab(String sanctionOrder, int roomNo, String roomType, int tcId);

	@Query(value = "select case when light_check='PASS' and fan_check='PASS' then final_allowed_candidates else 0 end  from  (SELECT   tc_academic_area_details_id,CASE    WHEN room_area >= 350 THEN 35   ELSE  "
			+ "CASE  WHEN room_area <= 200 THEN 0  ELSE CEIL(room_area / 15)  END   END AS candidate_capacity_by_area, "
			+ "CASE   WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_chairs, "
			+ "LEAST(CASE  WHEN room_area >= 350 THEN 35  ELSE  CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 15 END END, "
			+ "CASE WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END,"
			+ "CASE WHEN air_conditioning_room='No' then CASE   WHEN  room_area >= 200 THEN   ROUND((ROUND(ventilation_area / 0.12, 2))/10) ELSE 0 END END) AS final_allowed_candidates, "
			+ "CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check "
			+ "FROM training_center_academic_area_details "
			+ "WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3  and tc_id =?4)s", nativeQuery = true)
	public int getMaxPermissibleCandidateTheoryCumDomainLab(String sanctionOrder, int roomNo, String roomType,
			int tcId);

	@Query(value= "select case when light_check='PASS' and fan_check='PASS' then final_allowed_candidates else 0 end  from  (SELECT  tc_academic_area_details_id, CASE    WHEN room_area >= 350 THEN 35   ELSE  "
			+ "CASE  WHEN room_area <= 200 THEN 0  ELSE CEIL(room_area / 10)  END   END AS candidate_capacity_by_area, "
			+ "CASE   WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_chairs, "
			+ "LEAST(CASE  WHEN room_area >= 350 THEN 35  ELSE CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 10 END END, "
			+ "CASE WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END,"
			+ "CASE WHEN air_conditioning_room='No' then CASE   WHEN  room_area >= 200 THEN   ROUND((ROUND(ventilation_area / 0.12, 2))/10) ELSE 0 END END) AS final_allowed_candidates, "
			+ "CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check "
			+ "FROM training_center_academic_area_details WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3  and tc_id =?4)s", nativeQuery = true)
	public int getMaxPermissibleCandidateDomainLab(String sanctionOrder, int roomNo, String roomType, int tcId);

	@Query(value = "select case when light_check='PASS' and fan_check='PASS' then final_allowed_candidates else 0 end  from  (SELECT   tc_academic_area_details_id, CASE    WHEN room_area >= 350 THEN 35   ELSE  "
			+ "CASE  WHEN room_area <= 200 THEN 0  ELSE CEIL(room_area / 10)  END   END AS candidate_capacity_by_area, "
			+ "CASE   WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_chairs, "
			+ "CASE   WHEN cast(tablets AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_tablets, "
			+ "LEAST(CASE  WHEN room_area >= 350 THEN 35  ELSE CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 10 END END, "
			+ "CASE WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END, "
			+ "CASE WHEN cast(tablets AS integer) >= 35 THEN 35 ELSE cast(tablets AS integer)  END,"
			+ "CASE WHEN air_conditioning_room='No' then CASE   WHEN  room_area >= 200 THEN   ROUND((ROUND(ventilation_area / 0.12, 2))/10) ELSE 0 END END) AS final_allowed_candidates, "
			+ "CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check "
			+ "FROM training_center_academic_area_details WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3  and tc_id =?4)s", nativeQuery = true)
	public int getMaxPermissibleCandidateITLab(String sanctionOrder, int roomNo, String roomType, int tcId);

	@Query(value="select case when light_check='PASS' and fan_check='PASS' then final_allowed_candidates else 0 end  from  (SELECT   tc_academic_area_details_id, CASE WHEN room_area >= 350 THEN 35   ELSE  "
			+ "CASE  WHEN room_area <= 200 THEN 0  ELSE CEIL(room_area / 10)  END   END AS candidate_capacity_by_area, "
			+ "CASE   WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END AS  candidate_capacity_by_chairs, "
			+ "LEAST(CASE  WHEN room_area >= 350 THEN 35  ELSE CASE WHEN room_area <= 200 THEN 0 ELSE room_area / 10 END  "
			+ "END, CASE WHEN cast(candidates_chair AS integer) >= 35 THEN 35 ELSE cast(candidates_chair AS integer)  END,"
			+ "    CASE WHEN air_conditioning_room='No' then CASE   WHEN  room_area >= 200 THEN   ROUND((ROUND(ventilation_area / 0.12, 2))/10) ELSE 0 END END) AS final_allowed_candidates, "
			+ "CASE WHEN lights >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS light_check, "
			+ "CASE WHEN fans >= CEIL(room_area / 150.0) THEN 'PASS' ELSE 'FAIL' END AS fan_check "
			+ "FROM training_center_academic_area_details WHERE sanction_order = ?1 AND room_no = ?2 AND room_type = ?3  and tc_id =?4)s", nativeQuery = true)
	public int getMaxPermissibleCandidateTheoryClassRoom(String sanctionOrder, int roomNo, String roomType, int tcId);

	@Transactional
	@Modifying
	@Query(value = "delete from training_center_academic_area_Details where tc_id = ?1 and sanction_order = ?2 and room_type =?3 and room_no = ?4", nativeQuery = true)
	public int deleteAcademicRoomDetailsByRoomNo(int tcId, String sanctionOrder, String roomType, int roomNo, String loginId);

	@Query(value ="select LEAST(CASE WHEN female_toilet < 1 THEN 0 ELSE  "
			+ "CASE WHEN female_toilet >= 1 AND female_toilet < 3 THEN 15 ELSE "
			+ "CASE WHEN female_toilet >= 3 AND female_toilet < 5 THEN 45 ELSE  "
			+ "CASE WHEN female_toilet >= 5 AND female_toilet < 8 THEN 75 ELSE  "
			+ "CASE WHEN female_toilet >= 8 AND female_toilet < 11 THEN 120 ELSE  "
			+ "CASE WHEN female_toilet = 11 THEN 165 ELSE "
			+ "CASE WHEN female_toilet > 11 THEN (165 + (female_toilet - 11) * 15)	END END END END END END END,  "
			+ "CASE WHEN female_wash_basin < 1 THEN 0 ELSE "
			+ "CASE WHEN female_wash_basin = 1 THEN 15 ELSE "
			+ "CASE WHEN female_wash_basin = 2 THEN 45 ELSE  "
			+ "CASE WHEN female_wash_basin = 3 THEN 75 ELSE  "
			+ "CASE WHEN female_wash_basin = 4 THEN 120 ELSE  "
			+ "CASE WHEN female_wash_basin = 5 THEN 165 ELSE "
			+ "CASE WHEN female_wash_basin > 5 THEN (165 + (female_wash_basin - 5) * 15) END END END END END END END "
			+ ") capacity from training_center_toilets_wash_basin where tc_toilet_washbasin_id = ?1 and tc_id = ?2 and sanction_order = ?3", nativeQuery = true)
	public int getFemaleCandidateCapacity(Long tcAcademicAreaDetailsId, int tcId, String sanctionOrder);

	@Query(value ="select LEAST(CASE WHEN male_toilet < 1 THEN 0 ELSE "
			+ "CASE WHEN male_toilet >= 1 AND male_toilet < 2 THEN 20 ELSE "
			+ "CASE WHEN male_toilet >= 2 AND male_toilet < 3 THEN 75 ELSE  "
			+ "CASE WHEN male_toilet = 3 THEN 150 ELSE  "
			+ "CASE WHEN male_toilet > 3 THEN (150 + (male_toilet - 3) * 50) END END END END END,	 "
			+ "CASE WHEN male_urinals < 1 THEN 0 ELSE	 "
			+ "CASE WHEN male_urinals >= 1 AND male_urinals < 2 THEN 50 ELSE  "
			+ "CASE WHEN male_urinals >= 2 AND male_urinals < 3 THEN 125 ELSE  "
			+ "CASE WHEN male_urinals = 3 THEN 150 ELSE "
			+ "CASE WHEN male_urinals > 3 THEN (150 + (male_urinals - 3) * 50) END END END END END, "
			+ "CASE WHEN male_wash_basin < 1 THEN 0 ELSE  "
			+ "CASE WHEN male_wash_basin = 1 THEN 20 ELSE "
			+ "CASE WHEN male_wash_basin = 2 THEN 50 ELSE  "
			+ "CASE WHEN male_wash_basin = 3 THEN 75 ELSE  "
			+ "CASE WHEN male_wash_basin = 4 THEN 125 ELSE  "
			+ "CASE WHEN male_wash_basin = 5 THEN 150 ELSE "
			+ "CASE WHEN male_wash_basin > 5 THEN (150 + (male_wash_basin - 5) * 50) END END END END END END END) capacity  "
			+ "from training_center_toilets_wash_basin where tc_toilet_washbasin_id = ?1 and tc_id = ?2 and sanction_order = ?3", nativeQuery = true)
	public int getMaleCandidateCapacity(Long tcToiletWashBasinId, int tcId, String sanctionOrder);

}
