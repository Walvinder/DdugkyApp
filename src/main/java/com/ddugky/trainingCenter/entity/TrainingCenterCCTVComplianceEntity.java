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
@Table(name = "training_center_ip_enabled_camera")
public class TrainingCenterCCTVComplianceEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "tc_ip_enabled_camera_id")
	private Long tcIpEnabledCameraId;
	
	@Column(name = "tc_id")
	private int tcId;
	
	@Column(name = "section_no")
	private int sectionNo;
	
	@Column(name = "sanction_order")
	private String sanctionOrder;
	
	@Column(name = "central_monitor")
	private String centralMonitor;
	
	@Column(name = "central_monitor_file")
	private String centralMonitorFIle;
	
	@Column(name = "cctv_conformance")
	private String cctvConformance;
	
	@Column(name = "cctv_conformance_file")
	private String cctvConformanceFile;
	
	@Column(name = "cctv_storage")
	private String cctvStorage;
	
	@Column(name = "cctv_storage_file")
	private String cctvStorageFile;
	
	@Column(name = "dvr_static_ip")
	private String dvrStaticIp;
	
	@Column(name = "dvr_static_ip_file")
	private String dvrStaticIpFile;
	
	@Column(name = "ip_enabled")
	private String ipEnabled;
	
	@Column(name = "resolution")
	private String resolution;
	
	@Column(name = "video_stream")
	private String videoStream;
	
	@Column(name = "remote_access_browser")
	private String remoteAccessBrowser;
	
	@Column(name = "simultaneous_access")
	private String simultaneousAccess;
	
	@Column(name = "supported_protocols")
	private String supportedProtocols;
	
	@Column(name = "color_video_audio")
	private String colorVideoAudio;
	
	@Column(name = "storage_facility")
	private String storageFacility;
	
	@Column(name = "imei_no")
	private String imeiNo;
	
	@Column(name="org_id")
	private String orgId;
	
	@Column(name="hr_id")
	private int hrId;
	
	@Column(name="entity_code")
	private String entityCode;

	@Column(name = "created_on")
	private Date createdOn;

	@Column(name = "created_by")
	private String createdBy;

	@Column(name = "updated_on")
	private Date updatedOn;

	@Column(name = "updated_by")
	private String updatedBy;
}
