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
@Table(name = "residential_infrastructure_support")
public class TenthRequestEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "support_id")
	private Long supportId;
	
	@Column(name = "facility_id")
	private Integer facilityId;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "sanction_order")
    private String sanctionOrder;

	@Column(name = "safe_drinking")
	private String safeDrinking;
	
	@Column(name = "first_aid_kit")
	private String firstAidKit;
	
	@Column(name = "fire_fighting")
	private String fireFighting;
	
	@Column(name = "biometric_device")
	private String biometricDevice;
	
	@Column(name = "power_backup")
	private String powerBackup;
	
	@Column(name = "grievance_register")
	private String grievanceRegister;
	
	@Column(name = "power_backup_file")
	private String powerBackupFile;
	
	@Column(name = "safe_drinking_file")
	private String safeDrinkingFile;
	
	@Column(name = "first_aid_kit_file")
	private String firstAidKitFile;
	
	@Column(name = "fire_fighting_file")
	private String fireFightingFile;
	
	@Column(name = "biometric_device_file")
	private String biometricDeviceFile;
	
	@Column(name = "grievance_register_file")
	private String grievanceRegisterFile;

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
	
	@Column(name = "saction_status")
	private int sactionStatus;

}
