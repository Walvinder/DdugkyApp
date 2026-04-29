package com.ddugky.residentialFacility.requestEntity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Data
@Table(name = "residential_qteam_verification")
public class ResidentialQteamVerificationEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "rf_qteam_id")
	private Integer rfQteamId;
	
	@Column(name = "tc_id")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;
	
	@Column(name = "imei_no")
    private String imeiNo;

	@Column(name = "basic_info_status")
    private String basicInfoStatus;
	
	@Column(name = "basic_info_remark")
    private String basicInfoRemark;
	
	@Column(name = "infra_compliance_status")
	private String infraComplianceStatus;
	
	@Column(name = "infra_compliance_remark")
	private String infraComplianceRemark;
	
	@Column(name = "living_area_info_status")
	private String livingAreaInfoStatus;
	
	@Column(name = "living_area_info_remark")
	private String livingAreaInfoRemark;
	
	@Column(name = "toilet_status")
	private String toiletStatus;
	
	@Column(name = "toilet_remark")
	private String toiletRemark;
	
	@Column(name = "add_toilet_status")
	private String addToiletStatus;
	
	@Column(name = "add_toilet_remark")
	private String addToiletRemark;
	
	@Column(name = "non_living_area_status")
	private String nonLivingAreaStatus;
	
	@Column(name = "non_living_area_remark")
	private String nonLivingAreaRemark;
	
	@Column(name = "indoor_game_status")
	private String indoorGameStatus;
	
	@Column(name = "indoor_game_remark")
	private String indoorGameRemark;
	
	@Column(name = "rf_available_status")
	private String rfAvailableStatus;
	
	@Column(name = "rf_available_remark")
	private String rfAvailableRemark;
	
	@Column(name = "support_facility_available_status")
	private String supportFacilityAvailableStatus;
	
	@Column(name = "support_facility_available_remark")
	private String supportFacilityAvailableRemark;

	@Column(name = "created_by")
	private String createdBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "modify_by")
	private String modifyBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "modify_on")
	private Date modifyOn;

	@Column(name = "org_id")
	private String orgId;

	@Column(name = "hr_id")
	private String hrId;

	@Column(name = "entity_code")
	private String entityCode;

	@Column(name = "latitude")
	private String latitude;

	@Column(name = "longitude")
	private String longitude;

}
