package com.ddugky.trainingCenter.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TcAvailabilitySupportInfrasructureRespository extends JpaRepository<TcAvailabilitySupportInfrasructure, Long> {

	@Query(value ="select * from training_center_availability_support_infra where tc_id = ?1", nativeQuery = true)
	TcAvailabilitySupportInfrasructure getAvailabilitySupportInfrasructureInstance(int tcId);

}
