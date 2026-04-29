package com.ddugky.trainingCenter.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "training_center_common_equipment")
public class TrainingCenterCommonEquipment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "tc_common_equipment_id")
	private Long tcCommonEquipmentId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
		
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;
	
	@Column(name="ec_power_backup")
	private String ecPowerBackup;
	
	@Column(name="ec_power_backup_image")
	private String ecPowerBackupImage;
	
	@Column(name="biometric_device_install")
	private String biometricDeviceInstall;
	
	@Column(name="biometric_device_install_image")
	private String biometricDeviceInstallImage;
	
	@Column(name="cctv_monitor_install")
	private String cctvMonitorInstall;
	
	@Column(name="cctv_monitor_install_image")
	private String cctvMonitorInstallImage;
	
	@Column(name="document_storage_securing")
	private String documentStorageSecuring;
	
	@Column(name="document_storage_securing_image")
	private String documentStorageSecuringImage;
	
	@Column(name="printer_scanner")
	private int printerScanner;
	
	@Column(name="printer_scanner_image")
	private String printerScannerlImage;
	
	@Column(name="digital_camera")
	private int digitalCamera;
	
	@Column(name="digital_camera_image")
	private String digitalCameraImage;
	
	@Column(name="grievance_register")
	private String grievanceRegister;
	
	@Column(name="grievance_register_image")
	private String grievanceRegisterImage;
	
	@Column(name="minimum_equipment")
	private String minimumEquipment;
	
	@Column(name="minimum_equipment_image")
	private String minimumEquipmentImage;
	
	@Column(name="direction_boards")
	private String directionBoards;
	
	@Column(name="direction_boards_image")
	private String directionBoardsImage;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;


}
