package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CandidateSummativeService {

    private final CandidateSummativeDetailsRepository detailsRepo;
    private final CandidateSummativeMarksRepository marksRepo;
	private final SummativeMarksForOldCourseDetailsRepository smfocd;

    @Transactional
	public void processCandidateSummative(String candidateId) {
		
  // ----Fetch base data ----
	    Optional<CandidateSummativeDetailsProjection> opt =
	            detailsRepo.fetchCandidateSummativeDetails(candidateId);

	    if (opt.isEmpty()) {
	        return;
	    }

	    CandidateSummativeDetailsProjection p = opt.get();

	//---- check if record already exists or not ----
	    boolean detailsExists = detailsRepo.existsByCandidateId(candidateId);

	    if (detailsExists) {
	        return;
	    }

	    
	    // ----  Save candidate summative details ----
	    CandidateSummativeDetailsEntity details = new CandidateSummativeDetailsEntity();
	    details.setBatchId(p.getBatchId());
	    details.setCourseId(p.getCourseId());
	    details.setEntryType(p.getEntryType());
	    details.setCreatedBy(candidateId);
	    details.setCandidateId(candidateId);
	    details.setOrgId(p.getOrgId());
	    details.setHrId(p.getHrId());
	    details.setApprovalStatus("N");
	    details.setCreatedOn(LocalDateTime.now());

	    CandidateSummativeDetailsEntity savedDetails = detailsRepo.save(details);

	    // ----  Fetch marks nos module code wise/edp and domain wise ----
	    List<CandidateSummativeMarksProjection> marks = null;
	    
	    Double marksForOldCourse = 0.0;
	    
	    if("new".equals(p.getEntryType())) {
	    marks = marksRepo.fetchCandidateSummativeMarks(candidateId);
	    }
	    else  if("old".equals(p.getEntryType())) {
	    	marksForOldCourse = smfocd.fetchCandidateSummativeMarksForOldCourses(candidateId);
		    }
	    
	    if("new".equals(p.getEntryType())) {
	    if (marks == null || marks.isEmpty()) {
	        throw new IllegalStateException("No marks found for candidate " + candidateId);
	    }
	    }
	    if("old".equals(p.getEntryType())) {
	    if (marksForOldCourse == 0.0) {
	        throw new IllegalStateException("No marks found for candidate " + candidateId);
	    }
	    }

	    // ----. Save marks details----
	    if("new".equals(p.getEntryType())) {
	    List<CandidateSummativeMarksEntity> entities = marks.stream().map(m -> {
	                CandidateSummativeMarksEntity e = new CandidateSummativeMarksEntity();
	                e.setCandidateSummativeDetailsId(savedDetails.getCandidateSummativeDetailsId());
	                e.setNosModuleCode(String.valueOf(m.getNosModuleCode()));
	                e.setTheory(m.getSecuredMarks());
	                e.setApprovalStatus("N");
	                e.setCreatedBy(candidateId);
	                e.setCreatedOn(LocalDateTime.now());
	                return e;
	            }).toList();
	    marksRepo.saveAll(entities);
	    }
	    else  if("old".equals(p.getEntryType())) {
	  System.out.println("marksForOldCourse::"+marksForOldCourse);
	                SummativeMarksOldCourseDetailsEntity e = new SummativeMarksOldCourseDetailsEntity();
	                e.setCandidateSummativeDetails(savedDetails);
	                e.setTheory(marksForOldCourse);
	                e.setApprovalStatus("N");
	                e.setCreatedBy(candidateId);
	                e.setCreatedOn(LocalDateTime.now());
	              
	    smfocd.save(e);
	    }
	}
}
