package com.ddugky.cbtApi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateAnswersSubmissionDetailsRepository extends JpaRepository<CandidateAnswersSubmissionDetails, Long> 
{

}
