package com.ddugky.fieldVarification.entity;

import org.springframework.data.jpa.repository.JpaRepository;


public interface CaptiveEmpanelmentVerificationRepository
        extends JpaRepository<CaptiveEmpanelmentVerificationEntity, Integer> {


//    @Query("SELECT c FROM CaptiveEmpanelmentVarification c " +
//    	       "WHERE c.loginId = :loginId " +
//    	       "AND c.prnNo = :prnNo " +
//    	       "AND c.captEmpanelmentId = :captEmpanelmentId " +
//    	       "AND c.sectionName = :sectionName")
//    CaptiveEmpanelmentVarificationEntity getInstance(
//    	        @Param("loginId") String loginId,
//    	        @Param("prnNo") String prnNo,
//    	        @Param("captEmpanelmentId") Integer captEmpanelmentId,
//    	        @Param("sectionName") String sectionName);
}
