package com.ddugky.SecurtiyConfig.JwtHelper;

public class LoginVo {

	private String loginId;
	private String levelCd;
	private String levelRoleCd;
	private String entityCode;
	private String orgId;
	private String hrId;
	private String institute;
	private String traingCenterCode;

	public LoginVo(String loginId, String levelCd, String levelRoleCd, String orgId, String hrId, String institute,
			String traingCenterCode, String entityCode) {
		super();
		this.loginId = loginId;
		this.levelCd = levelCd;
		this.levelRoleCd = levelRoleCd;
		this.orgId = orgId;
		this.hrId = hrId;
		this.institute = institute;
		this.traingCenterCode = traingCenterCode;
		this.entityCode = entityCode;

	}

	public String getLoginId() {
		return loginId;
	}

	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	public String getLevelCd() {
		return levelCd;
	}

	public void setLevelCd(String levelCd) {
		this.levelCd = levelCd;
	}

	public String getLevelRoleCd() {
		return levelRoleCd;
	}

	public void setLevelRoleCd(String levelRoleCd) {
		this.levelRoleCd = levelRoleCd;
	}

	public String getOrgId() {
		return orgId;
	}

	public void setOrgId(String orgId) {
		this.orgId = orgId;
	}

	public String getHrId() {
		return hrId;
	}

	public void setHrId(String hrId) {
		this.hrId = hrId;
	}

	public String getEntityCode() {
		return entityCode;
	}

	public void setEntityCode(String entityCode) {
		this.entityCode = entityCode;
	}

	public String getInstitute() {
		return institute;
	}

	public void setInstitute(String institute) {
		this.institute = institute;
	}

	public String getTraingCenterCode() {
		return traingCenterCode;
	}

	public void setTraingCenterCode(String traingCenterCode) {
		this.traingCenterCode = traingCenterCode;
	}

	@Override
	public String toString() {
		return "LoginVo [loginId=" + loginId + ", levelCd=" + levelCd + ", levelRoleCd=" + levelRoleCd + ", entityCode="
				+ entityCode + ", orgId=" + orgId + ", hrId=" + hrId + ", institute=" + institute
				+ ", traingCenterCode=" + traingCenterCode + "]";
	}

	public LoginVo() {
		super();
	}

}
