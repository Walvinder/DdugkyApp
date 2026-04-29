package com.ddugky.residentialFacility.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ddugky.residentialFacility.requestEntity.FourthLivingAreaRequestEntity;

@Repository
public interface FourthLivingRoomRepository extends JpaRepository<FourthLivingAreaRequestEntity, Integer> {

	@Query(value = "select room_number, area from residential_living_area",nativeQuery = true)
	public List<Object[]> getLivingArea(int int1);

	@Query(value ="select room_number from residential_living_area where training_centre = ?1 and sanction_order =?2 and facility_id = ?3 ", nativeQuery = true)
	public List<Integer> getRoomNumbers(Integer tcId, String sanctionOrder, Integer facilityId);

}
