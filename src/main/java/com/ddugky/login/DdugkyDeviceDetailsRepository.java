package com.ddugky.login;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DdugkyDeviceDetailsRepository extends JpaRepository<DdugkyDeviceDetails, Long> {

	@Query(value="select * from ddugky_device_details where login_id = ?1", nativeQuery = true)
	DdugkyDeviceDetails getDeviceInstanceByLoginId(String loginId);

}
