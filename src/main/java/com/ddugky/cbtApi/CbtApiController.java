package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.ws.rs.core.MediaType;

@RequestMapping("/ddugkyapp/cbtApi")
@RestController
public class CbtApiController {
	@Autowired
	private QuestionSetService questionSetService;

	@Autowired
	private CandidateSummativeService candidateSummativeService;

	@GetMapping("/testing")
	public String getTested() {
		return "Working well";
	}
	

	@PostMapping("/getQS")
	public Map<String, QuestionSetDto> getQuestionSet2(@RequestBody Map<String, String> body) {

		String candidateId = body.get("candidateId");
		String languageId = body.get("languageId");

		QuestionSetDto questionset = questionSetService.getQuestionSetById(candidateId, languageId);

		return Collections.singletonMap("questionset", questionset);
	}

	// method to store answers submitted by candidate (by Basant)
	@PostMapping(value = "/submitExam", consumes = MediaType.APPLICATION_JSON, produces = MediaType.APPLICATION_JSON)
	public ResponseEntity<ApiResponse> submitExam(@Valid @RequestBody CandidateAnswersDTO dto) {

		try {
			if (dto == null || dto.getCand_id() == null || dto.getCand_id().trim().isEmpty()) {
				return ResponseEntity.ok(new ApiResponse(200, "Empty answer details submitted"));
			}
			boolean candidateExists = questionSetService.checkIfCandidatePresentOrNot(dto.getCand_id());

			if (!candidateExists) {
				return ResponseEntity.ok(new ApiResponse(200, "Invalid Candidate"));
			}

			CandidateAnswersSubmissionDetails details = new CandidateAnswersSubmissionDetails();

			details.setCandidateId(dto.getCand_id());
			details.setBatchId(dto.getBatch_id());
			details.setExamId(dto.getExam_id());
			details.setQuestionSetId(dto.getQuestion_set_id());
			details.setAttendance("P");

			details.setExamCompletionFlag(
					dto.getExam_id() != null && !dto.getExam_id().isEmpty() && !"NULL".equals(dto.getExam_id()));

			details.setCreatedOn(LocalDateTime.now());

			List<SubmittedAnswersDetails> answerList = dto.getQues_and_ans().stream().map(q -> {

				SubmittedAnswersDetails a = new SubmittedAnswersDetails();

				a.setQuestionId(q.getQuestion_id());
				a.setAnswerGiven(q.getAnswer_given());
				a.setSubmission(details);
				a.setCategory(q.getCategory());
				a.setMarkPerQuestion(q.getMarkPerQuestion());
				a.setCreatedOn(LocalDateTime.now());

				return a;
			}).toList();

			details.setAnswers(answerList);

			String returnValue = questionSetService.saveCandidateSubmittedAnswers(details);

			if (returnValue != null && !returnValue.isEmpty()) {
				candidateSummativeService.processCandidateSummative(dto.getCand_id());
			}

			return ResponseEntity.ok(new ApiResponse(200, "Answers submitted successfully"));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ApiResponse(200, "Invalid Candidate"));
		}
	}

}
