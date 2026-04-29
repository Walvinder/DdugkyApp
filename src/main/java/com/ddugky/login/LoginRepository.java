package com.ddugky.login;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ddugky.Entity.MstUserEntity;

import jakarta.transaction.Transactional;

@Repository
public interface LoginRepository extends JpaRepository<MstUserEntity, Integer> {

	@Query("SELECT u.userCd FROM MstUserEntity u WHERE u.loginId = :loginId")
	Integer  findUserCdByLoginId(@Param("loginId") String loginId);

	@Query(value = "select exists (select 1 from mst_app_version where app_version = ?1 and app_name = 'DDU-GKY-APP' and app_status ='Active')", nativeQuery = true)
	public boolean appVersionStatus(String appVersion);

	@Query(value = "Select user_cd,login_id,password,active_flag,login_status,text(password_modified_on) as password_modified_on,level_cd,text(date_trunc('second', last_api_access_on)) as last_api_access_on, login_attempt, last_failure_attempt_on from mst_user where login_id = ?1 ", nativeQuery = true)
	List<Object[]> getUserbyLoginId(String loginId);

	Optional<MstUserEntity> findByLoginId(String loginId);

	@Transactional
	@Modifying
	@Query(value = "Update mst_user set  last_success_attempt_on = now(), last_api_access_on = now() where login_id = ?1", nativeQuery = true)
	void updateLoginStatus(String loginId);

	@Query(value = "select  user_name ,level_cd, user_design,login_id,org_id,hr_id,entity_code "
			+ "	from( select  user_name ,level_cd, user_design,login_id,org_id,hr_id "
			+ "	from mst_user where login_id =?1 and active_flag ='Y' )a  "
			+ "	join "
			+ "	(select login_id ,entity_code from mst_assign_role where login_id =?1 )b using(login_id)  ", nativeQuery = true)
	List<String[]> getUserBasicDetails(String loginId);

	@Query(value = "Select user_cd,login_id,password,active_flag,login_status,text(password_modified_on) as password_modified_on,level_cd,text(date_trunc('second', last_api_access_on)) as last_api_access_on,role_cd from mst_user where login_id = ?1 and role_cd =?2 ", nativeQuery = true)
	List<Object[]> getUserWithRole(String loginId, String roleType);

	@Query(value = "Select * from mst_admin_level  where level_admin_cd in (Select distinct level_role from mst_assign_role ar where ar.login_id = ?1 )", nativeQuery = true)
	List<Object[]> getUserAssignedLevels(String loginId);

	@Query(value =  "select exists (select login_id from mst_user where login_id = ?1  ) ", nativeQuery = true)
	boolean checkLoginId(String loginId);

	@Transactional
	@Modifying
	@Query(value="update mst_user set login_status = 'Active'   where login_id = ?1" , nativeQuery = true)
	void processLogout(String loginId);

	@Query(value =  " SELECT level_short_name_id,level_NAME FROM mst_level_short_name where level_short_name_id  "
			+ " in(Select distinct left(entity_code,2) from mst_assign_role ar where ar.login_id = ?1 ) ; ", nativeQuery = true)
	List<Object[]> getuserLevel(String loginId);

	@Query(value="Select f.form_cd,f.form_name,m.module_cd,f.uri,m.module_name,m.scheme_cd,m.scheme_name,null as is_permission  "
			+ "from mst_form_module f join mst_module m on (f.module_cd = m.module_cd) join ( Select distinct rde.form_cd ,rde.module_cd from mst_role_detail rde  "
			+ "where rde.role_cd in (Select distinct asr.role_cd from mst_assign_role asr where asr.login_id = ?1 and asr.level_role = ?2))r "
			+ "on (f.form_cd = r.form_cd and f.module_cd = r.module_cd) where scheme_cd = '3' order by m.created_on asc ", nativeQuery = true)
	public List<Object[]> getFormDetails(String loginId, String levelRoleCd);

	@Query(value = "Select f.form_cd,f.form_name,m.module_cd,f.uri,m.module_name,m.scheme_cd,m.scheme_name,null as is_permission "
			+ "from mst_form_module f join mst_module m on (f.module_cd = m.module_cd) where f.form_cd ='TRAINING_CENTER_VERIFICATION'", nativeQuery = true)
	public List<Object[]> getFormStaticDetails();

	@Transactional
	@Modifying
	@Query(value="update mst_user set login_attempt = '0'   where user_cd = ?1" , nativeQuery = true)
	void updateLoginAttempt(int userCd);



}
