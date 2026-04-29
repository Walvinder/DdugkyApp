package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.residentialFacility.requestEntity.ResidentialSrlmVerificationEntity;

public interface ResidentialSrlmVerificationRepository extends JpaRepository<ResidentialSrlmVerificationEntity, Long> {

	@Query(value = "select * from residential_srlm_verification where tc_id =?1 and sanction_order =?2", nativeQuery = true)
	public ResidentialSrlmVerificationEntity getResidentialSrlmVerificationEntityInstance(int trainingCenterId,
			String sanctionOrder);

}
