package com.ddugky.Entity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MstUserRepository extends JpaRepository<MstUserEntity, Integer> {

	
	@Query(value = "select * from mst_user where login_id =?1", nativeQuery =  true)
	Optional<MstUserEntity> getInstanceByLoginId(String loginId);
	
	@Query(value = "select password from mst_user where login_id =?1", nativeQuery =  true)
	String getPasswordById(String loginId);

}
