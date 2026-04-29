package com.ddugky.cbtApi;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class QuestionSetService {
	
	@Autowired
	ExamRepo examRepo;
	
	@Autowired 
	CandidateAnswersSubmissionDetailsRepository casdr;

	public QuestionSetDto getQuestionSetById(String candId, String languageId) {

		Long examId = 0L;
		JSONObject setsObj = null;
		QuestionSetDto dto = null;
	    try {
    	examId = examRepo.getExamIdByCandidateId(candId);
    	//System.out.println("examId::"+examId+"::languageId::"+languageId);
    	if( examId!=null) {
         setsObj = getAllSets(examId,candId, languageId);
    	}
    	else {
    		setsObj = null;
    	}

//        System.out.println("setsObj::"+setsObj.length());
       // System.out.println("setsObj value ::"+setsObj.toString());
        if(setsObj!=null) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        String batchId = setsObj.getString("batch_id");
        String examDateTime = setsObj.getString("exam_date_time");
        String candidateId = candId;
        String exam_Id = String.valueOf(setsObj.getLong("exam_id"));

        //System.out.println("examDateTime::"+examDateTime); 
        JSONArray questionSetsArray = setsObj.getJSONArray("question_sets");
        
        //System.out.println("questionSetsArray::"+questionSetsArray.length());
        JSONObject selectedSet = null;

        for (int i = 0; i < questionSetsArray.length(); i++) {
            JSONObject qsObj = questionSetsArray.getJSONObject(i);
         
                selectedSet = qsObj;
             
        }

        if (selectedSet == null) {
            throw new RuntimeException("Question set not found!");
        }

         dto = new QuestionSetDto();
        dto.setExamId(exam_Id);
        dto.setBatchId(batchId);
        dto.setCandidateId(candidateId);
        String qSetId = examRepo.getQuesSetIdByCandidateId(candidateId);
        dto.setQuestionSetId(qSetId != null ? qSetId : null);
        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime ldt = LocalDateTime.parse(examDateTime);

        Timestamp examDandT = Timestamp.valueOf(ldt);
        //System.out.println("examDandT::::"+examDandT);
        dto.setExamDateTime(examDandT);

        JSONArray questionArray = selectedSet.getJSONArray("question");
        List<QuestionDto> questionDtoList = new ArrayList<>();

        for (int i = 0; i < questionArray.length(); i++) {
            JSONObject qObj = questionArray.getJSONObject(i);

            QuestionDto qDto = new QuestionDto();
            qDto.setQuestionId(qObj.get("question_id").toString());
            qDto.setQuestionValue(qObj.getString("question_value"));
            qDto.setMarkPerQuestion(qObj.getBigDecimal("marks_per_qs"));

            JSONArray optionArray = qObj.getJSONArray("option");
            List<Options> options = new ArrayList<>();

            for (int j = 0; j < optionArray.length(); j++) {
                JSONObject oObj = optionArray.getJSONObject(j);
                Options opt = new Options(oObj.getString("option_key"), oObj.getString("option_value"));
                options.add(opt);
            }

            qDto.setOptions(options);
            questionDtoList.add(qDto);
        }

        dto.setQuestions(questionDtoList);
        }
        return dto;

    } catch (Exception ex) {
        // Log error (you can replace with Logger)
       // System.err.println("Failed to parse question set: " + ex.getMessage());
        ex.printStackTrace();

        // Return null or throw custom exception depending on requirement
        return null;
    }
}
	
	//check candidate present or not
	public boolean checkIfCandidatePresentOrNot(String candidateId) {
		boolean returnValue = false;
				String questionSetId = examRepo.getQuesSetIdByCandidateId(candidateId);
				if(questionSetId==null || questionSetId.trim().isEmpty()) {
					returnValue = false;
				}
				else {
					returnValue = true;
				}
		return returnValue;
	}

// save Answers submitted by candidate (basant)
public String saveCandidateSubmittedAnswers(CandidateAnswersSubmissionDetails casd) {
	String returnValue = null;
	CandidateAnswersSubmissionDetails c = casdr.save(casd);
	if (c.getId() != 0L) {
		returnValue = "record submitted succesfully";
	}
	return returnValue;
}

private JSONObject toJsonObjSetDTO(ExamEntity exam, String language) throws JSONException {
    JSONObject obj = new JSONObject();
    obj.put("exam_id", exam.getId().toString());
    obj.put("batch_id", exam.getBatch());
    obj.put("exam_date_time", exam.getDateOfExam().toString());
    JSONArray setsArray = new JSONArray();
    for (ExamSet set : exam.getSets()) {
        ExamSetDTO dto = new ExamSetDTO(set,language);
        setsArray.put(dto.toJson());
    }

    obj.put("question_sets", setsArray);
    return obj;
}

@Transactional
public JSONObject getAllSets(Long examId, String candId, String language) throws JSONException {
    //Optional<ExamEntity> examOpt = examRepository.findById(examId);
	Optional<ExamEntity> examOpt = examRepo.findExamByIdAndCandidateId(examId, candId);
    if (examOpt.isPresent()){
        ExamEntity exam = examOpt.get();
        List<ExamSet> candidateSets = exam.getSets().stream()
                .filter(s -> candId.equals(s.getCandidate_id()))   // use getCandidateId() if you renamed
                .toList();

        // Optional: if you expect exactly ONE set per candidate, you can enforce it:
        if (candidateSets.isEmpty()) {
            throw new EntityNotFoundException("No set found for candidate " + candId + " in exam " + examId);
        }
        
        // to update mark question wise in examset questions
        
        examRepo.updateMarkQuestionWise(examId,candId);

        // Replace exam.sets with only this candidate's set(s)
        exam.setSets(new ArrayList<>(candidateSets));
        if (!"en".equalsIgnoreCase(language)) {

            List<ExamQuestionLangProjection> rows =
            		examRepo.fetchQuestionsWithLanguage(examId, candId, language);

            JSONArray questions = new JSONArray();

            for (ExamQuestionLangProjection r : rows) {
                JSONObject q = new JSONObject();
                q.put("question_id", r.getBaseQuestionId());
                q.put("question_value", r.getQuestion());
                q.put("marks_per_qs", r.getMarkPerQs());
                q.put("language", language);
                JSONObject op = new JSONObject();
                op.put("A", r.getOption1());
                op.put("B", r.getOption2());
                op.put("C", r.getOption3());
                op.put("D", r.getOption4());
                JSONArray formattedOptions = new JSONArray();

                for (String key : Arrays.asList("A", "B", "C", "D")) {
                    JSONObject optionPair = new JSONObject();
                    optionPair.put("option_key", key);
                    optionPair.put("option_value", op.optString(key, ""));
                    formattedOptions.put(optionPair);
                }

                q.put("option", formattedOptions);
                questions.put(q);
            }

            JSONObject setObj = new JSONObject();
            setObj.put("question_set_id", rows.get(0).getSetId()); // ✅ CORRECT PLACE
            setObj.put("question", questions);

            JSONArray setsArray = new JSONArray();
            setsArray.put(setObj);

            JSONObject obj = new JSONObject();
            obj.put("exam_id", exam.getId());
            obj.put("batch_id", exam.getBatch());
            obj.put("exam_date_time", exam.getDateOfExam().toString());
            obj.put("question_sets", setsArray);

            return obj;
        }

        return toJsonObjSetDTO(exam, language);
    } else {
        throw new EntityNotFoundException();
    }
}

}
