package com.ddugky.ojtPlan;

import java.time.LocalDateTime;
import java.util.Date;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "ojt_plan_ddugky", schema = "public")
public class OjtPlanDdugkyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ojt_plan_id")
    private Long ojtPlanId;

    
    
    @Column(name = "training_center_id")
    private Long trainingCenterId;
    
    @Column(name = "batch_id")
    private Long batchId;
    
    
    @Column(name = "no_of_Candidates_for_Ojt")
    private Integer noOfCandidatesForOjt;
    
    @Column(name = "batch_size")
    private Integer batchSize;

    @Column(name = "employer_id")
    private Integer employerId;
    
    @Column(name = "workplace_id")
    private Integer workplaceId;

    @Column(name = "nature_of_ojt")
    private String natureOfOjt;

    @Column(name = "total_ojt_duration")
    private String totalOjtDurationInHour;
    
    
    @Column(name = "ojt_start_date")
    private Date batchOjtStartDate;
    
    @Column(name = "ojt_end_date")
    private Date batchOjtEndDate;
    
    @Column(name = "state_code")
    private String stateCode;
    

    @Column(name = "stipend")
    private String stipend;

    @Column(name = "no_of_candidates")
    private Long noOfCandidates;

    @Column(name = "sanction_order")
    private String sanctionOrder;
    
    @Column(name = "sanction_order_date")
    private String sanctionOrderDate;
    
    @Column(name = "department")
private String department;
   
    @Column(name = "supervisor_name")
private String supervisorName;



    @Column(name = "pia_code", length = 20)
    private String piaCode;
    
    @Column(name = "pia_name", length = 20)
    private String piaName;

    @Column(name = "hr_id", length = 20)
    private String hrId;

    @Column(name = "org_id", length = 20)
    private String orgId;

    @Column(name = "entity_code", length = 20)
    private String entityCode;


    @CreationTimestamp
    private LocalDateTime created_on= LocalDateTime.now();

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "updated_on")
    private Date  updatedOn;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "status", length = 5)
    private String status;

    // === Getters and Setters ===
    public Long getOjtPlanId() {
        return ojtPlanId;
    }

    public void setOjtPlanId(Long ojtPlanId) {
        this.ojtPlanId = ojtPlanId;
    }

    

    public Long getBatchId() {
		return batchId;
	}

	public void setBatchId(Long batchId) {
		this.batchId = batchId;
	}

	public Integer getEmployerId() {
        return employerId;
    }

    public void setEmployerId(Integer employerId) {
        this.employerId = employerId;
    }

    public String getNatureOfOjt() {
        return natureOfOjt;
    }

    public void setNatureOfOjt(String natureOfOjt) {
        this.natureOfOjt = natureOfOjt;
    }

    public String getTotalOjtDurationInHour() {
		return totalOjtDurationInHour;
	}

	public void setTotalOjtDurationInHour(String totalOjtDurationInHour) {
		this.totalOjtDurationInHour = totalOjtDurationInHour;
	}

	public String getStipend() {
        return stipend;
    }

    public void setStipend(String stipend) {
        this.stipend = stipend;
    }

    public Long getNoOfCandidates() {
        return noOfCandidates;
    }

    public void setNoOfCandidates(Long noOfCandidates) {
        this.noOfCandidates = noOfCandidates;
    }

    public String getSanctionOrder() {
        return sanctionOrder;
    }

    public void setSanctionOrder(String sanctionOrder) {
        this.sanctionOrder = sanctionOrder;
    }

    public String getPiaCode() {
        return piaCode;
    }

    public void setPiaCode(String piaCode) {
        this.piaCode = piaCode;
    }

    public String getHrId() {
        return hrId;
    }

    public void setHrId(String hrId) {
        this.hrId = hrId;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }


    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    

    public Date getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(Date updatedOn) {
		this.updatedOn = updatedOn;
	}

	public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

	public LocalDateTime getCreated_on() {
		return created_on;
	}

	public void setCreated_on(LocalDateTime created_on) {
		this.created_on = created_on;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getSanctionOrderDate() {
		return sanctionOrderDate;
	}

	public void setSanctionOrderDate(String sanctionOrderDate) {
		this.sanctionOrderDate = sanctionOrderDate;
	}

	public String getPiaName() {
		return piaName;
	}

	public void setPiaName(String piaName) {
		this.piaName = piaName;
	}

	public Integer getBatchSize() {
		return batchSize;
	}

	public void setBatchSize(Integer batchSize) {
		this.batchSize = batchSize;
	}

	public Integer getNoOfCandidatesForOjt() {
		return noOfCandidatesForOjt;
	}

	public void setNoOfCandidatesForOjt(Integer noOfCandidatesForOjt) {
		this.noOfCandidatesForOjt = noOfCandidatesForOjt;
	}

	public Integer getWorkplaceId() {
		return workplaceId;
	}

	public void setWorkplaceId(Integer workplaceId) {
		this.workplaceId = workplaceId;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getSupervisorName() {
		return supervisorName;
	}

	public void setSupervisorName(String supervisorName) {
		this.supervisorName = supervisorName;
	}

	public Long getTrainingCenterId() {
		return trainingCenterId;
	}

	public void setTrainingCenterId(Long trainingCenterId) {
		this.trainingCenterId = trainingCenterId;
	}

	public Date getBatchOjtStartDate() {
		return batchOjtStartDate;
	}

	public void setBatchOjtStartDate(Date batchOjtStartDate) {
		this.batchOjtStartDate = batchOjtStartDate;
	}

	public Date getBatchOjtEndDate() {
		return batchOjtEndDate;
	}

	public void setBatchOjtEndDate(Date batchOjtEndDate) {
		this.batchOjtEndDate = batchOjtEndDate;
	}
	
    
    
}

	
	
	
	
