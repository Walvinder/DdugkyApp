package com.ddugky.Entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "mst_user")
public class MstUserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_cd")
	private Integer userCd;

	@Column(name = "login_id")
	private String loginId; // used for login

	@Column(name = "password")
	private String password; // used for login


	@Column(name = "entity_code")
	private String entityCode;

	@Column(name = "level_cd")
	private String levelCd;

	@Column(name = "user_name")
	private String userName;

	@Column(name = "email_id")
	private String emailId;

	@Column(name = "mobile")
	private String mobile;

	@Column(name = "user_design")
	private String userDesign;


	@Column(name = "active_flag")
	private String activeFlag; // used for user is active or deleted || check user is blocked or not as per
								// nrlm

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;
	
	@Column(name = "login_attempt")
	private Integer loginAttempt ;

	@Column(name = "login_status") // check user is active/locked/logged as per nrlm
	private String loginStatus;

	@Column(name = "login_flag")
	private String loginFlag; // used for user is logged in or not || used for if login fail attempt inc. as
								// per nrlm

	@Column(name = "user_token")
	private String userToken;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "last_success_attempt_on")
	private Date lastSuccessAttemptOn;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "password_modified_on")
	private Date passwordModifiedOn; // used for password expiration

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "last_failure_attempt_on")
	private Date lastFailureAttemptOn;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "last_api_access_on")
	private Date lastApiAccessOn;
	
	@Column(name = "org_id")
	private String orginationId;
	
	@Column(name = "hr_id")
	private String hrId;


	

}
