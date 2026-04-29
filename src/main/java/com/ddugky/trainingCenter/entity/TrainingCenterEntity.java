package com.ddugky.trainingCenter.entity;

import java.time.LocalDateTime;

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
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "training_centers")
public class TrainingCenterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "sanction_order")
    private String sanctionOrder;

    @Column(name = "district_code")
    private String districtCode;

    @Column(name = "type_of_training_center")
    private String typeOfTrainingCenter;

    @Column(name = "training_center_name")
    private String trainingCenterName;

    @Column(name = "training_center_nature")
    private String trainingCenterNature;

    @Column(name = "training_center_special_area")
    private String trainingCenterSpecialArea;

    @Column(name = "training_center_address_type")
    private String trainingCenterAddressType;

    @Column(name = "training_center_building_no")
    private String trainingCenterBuildingNo;

    @Column(name = "training_center_street1")
    private String trainingCenterStreet1;

    @Column(name = "training_center_street2")
    private String trainingCenterStreet2;

    @Column(name = "training_center_city")
    private String trainingCenterCity;

    @Column(name = "training_center_pincode")
    private String trainingCenterPincode;

    @Column(name = "training_center_parliamentary_constituency")
    private String trainingCenterParliamentaryConstituency;

    @Column(name = "training_center_assembly_constituency")
    private String trainingCenterAssemblyConstituency;

    @Column(name = "centre_incharge")
    private String centreIncharge;

    @Column(name = "mobile_no")
    private String mobileNo;

    @Column(name = "email")
    private String email;

    @Column(name = "ownership_of_building")
    private String ownershipOfBuilding;

    @Column(name = "roof_of_the_building")
    private String roofOfTheBuilding;

    @Column(name = "structurally_sound")
    private String structurallySound;

    @Column(name = "self_declaration_path")
    private String selfDeclarationPath;

    @Column(name = "building_plan_path")
    private String buildingPlanPath;

    @Column(name = "photos_building_path")
    private String photosBuildingPath;

    @Column(name = "photos_walls_path")
    private String photosWallsPath;

    @Column(name = "training_center_id", unique = true)
    private String trainingCenterId;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @Column(name = "city_category")
    private String cityCategory;

    @Column(name = "center_email_id")
    private String centerEmailId;

    @Column(name = "center_mobile_no")
    private String centerMobileNo;

    @Column(name = "landline_no")
    private String landlineNo;

    @Column(name = "tc_status")
    private String tcStatus;

    @Column(name = "org_id")
    private String orgId;

    @Column(name = "hr_id")
    private String hrId;

    @Column(name = "area")
    private String area;

    @Column(name = "painting")
    private String painting;

    @Column(name = "tc_total_capacity")
    private int tcTotalCapacity;

    @Column(name = "tc_male_capacity")
    private int tcMaleCapacity;

    @Column(name = "tc_female_capacity")
    private int tcFemaleCapacity;

    @Column(name = "final_capacity")
    private int finalCapacity;
}