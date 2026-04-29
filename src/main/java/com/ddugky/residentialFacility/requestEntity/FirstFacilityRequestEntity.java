package com.ddugky.residentialFacility.requestEntity;

import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "residential_facility")
public class FirstFacilityRequestEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "res_facility_id")
	private Long resFacilityId;
	
	@Column(name = "status")
	private String status;

	@Column(name = "sanction_order")
    private String sanctionOrder;
	
	@Column(name = "scheme_name")
    private String schemeName;
	
	@Column(name = "training_centre")
    private int trainingCentre;
	
	@Column(name = "residential_facility_name")
    private String residentialFacilityName;
	
	@Column(name = "residential_type")
    private String residentialType;
	
	@Column(name = "residential_center_location")
    private String residentialCenterLocation;
	
	@Column(name = "house_no")
    private String houseNo;
	
	@Column(name = "street_no1")
    private String streetNo1;
	
	@Column(name = "street_no2")
    private String streetNo2;
	
	@Column(name = "land_mark")
    private String landMark;
	
	@Column(name ="locality")
	private String locality;
	
	@Column(name = "state_code")
    private String stateCode;
	
	@Column(name = "district_code")
    private String districtCode;
	
	@Column(name = "block_code")
    private String blockCode;
	
	@Column(name = "gp_code")
    private String gpCode;
	
	@Column(name ="ulb_code")
	private String ulbCode;
	
	@Column(name ="ward_code")
	private String wardCode;
	
	@Column(name = "village_code")
    private String villageCode;
	
	@Column(name = "police_station")
    private String policeStation;
	
	@Column(name = "pincode")
    private String pincode;
	
	@Column(name = "mobile")
    private String mobile;
	
	@Column(name = "residential_facility_phone_no")
    private String residentialFacilityPhoneNo;
	
	@Column(name = "email")
    private String email;
	
	@Column(name = "type_of_area")
    private String typeOfArea;
	
	@Column(name = "latitude")
    private String latitude;
	
	@Column(name = "longitude")
    private String longitude;
	
	@Column(name="radius")
	private int radius;
	
	@Column(name = "geo_address")
    private String geoAddress;
    
    @Column(name = "category_of_tc")
    private String categoryOfTC;
    
    @Column(name = "dist_bus_stand")
    private String distBusStand;
    
    @Column(name = "dist_auto_stand")
    private String distAutoStand;
    
    @Column(name = "dist_rail_stand")
    private String distRailStand;
    
    @Column(name = "dist_from_tc")
    private String distfromTC;
    
    @Column(name = "pick_up_drop")
    private String pickUpDrop;
    
    @Column(name = "ward_name")
    private String wardName;
    
    @Column(name = "ward_gender")
    private String wardGender;
    
    @Column(name = "ward_employee_id")
    private String wardEmployeeId;
    
    @Column(name = "ward_address")
    private String wardAddress;
    
    @Column(name = "ward_email")
    private String wardEmail;
    
    @Column(name = "ward_mobile")
    private String wardMobile;
    
    @Column(name = "ward_remarks")
    private String wardRemarks;
    
    @Column(name = "emp_letter_file")
    private String empLetterFile;
    
    @Column(name = "police_verification_file")
    private String policeVerificationFile;

	@Column(name = "org_id")
	private String orgId;

	@Column(name = "hr_id")
	private String hrId;
	
	@Column(name = "entity_code")
	private String entityCode;
	
	@Column(name = "total_rf_capacity")
	private String totalRfCapacity;
	
	@Column(name = "rf_status")
	private String rfStatus;
    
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
	
	@Column(name = "saction_status")
	private int sactionStatus;
	    
}
