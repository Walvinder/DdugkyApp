package com.ddugky.residentialFacility;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.ddugky.Entity.CommonEntity;

@Repository
public interface ResidentialFacilityRepository extends JpaRepository<CommonEntity, Integer> {

	@Transactional
	@Modifying
	@Query(value = "update residential_facility set status =?4 , q_team_remark=?3 where res_facility_id=?2 and created_by =?1 ;", nativeQuery = true)
	void updateQTeamActon(String loginId, Integer facilityId, String remark, String status);

	@Transactional
	@Modifying
	@Query(value = "update residential_facility set status =?4 , srlm_remark=?3 where res_facility_id=?2 and created_by =?1 ;", nativeQuery = true)
	void updateSrlmActon(String loginId, Integer facilityId, String remark, String status);

}