package com.ddugky.Entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.transaction.Transactional;

public interface SaltPasswordRepository extends JpaRepository<SaltPasswordEntity, Long> {

	@Query(value = "select exists(select 1 from ddugky_app_salt_password where login_id= ?1 and nonce = ?2)", nativeQuery = true)
	boolean existOrNot(String loginId, String nonce);

	@Transactional
	@Modifying
	@Query(value = "delete from ddugky_app_salt_password where login_id= ?1 and nonce = ?2 ", nativeQuery = true)
	void deleteById(String loginId, String nonce);

	@Query(value = "select * from ddugky_app_salt_password where login_id= ?1", nativeQuery = true)
	public SaltPasswordEntity getById(String username);
	
	@Query(value = "select nonce from ddugky_app_salt_password where login_id= ?1", nativeQuery = true)
	String getNonceByLogin(String loginId);

}
