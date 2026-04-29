package com.ddugky.residentialFacility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ddugky.residentialFacility.requestEntity.ResidentialQteamVerificationEntity;

public interface ResidentialQteamVerificationRepository extends JpaRepository<ResidentialQteamVerificationEntity, Long> {

	@Query(value = "select * from residential_qteam_verification where tc_id =?1 and sanction_order =?2", nativeQuery = true)
	public ResidentialQteamVerificationEntity getResidentialQteamVerificationEntityInstance(int trainingCenterId,
			String sanctionOrder);

}
