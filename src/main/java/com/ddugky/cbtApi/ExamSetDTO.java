package com.ddugky.cbtApi;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ExamSetDTO {

    private final String set_id;
    private final List<ExamSetQuestionsDTO> questions;

    public ExamSetDTO(ExamSet set, String language) {

        this.set_id = set.getSet_id();

        this.questions = set.getExamSetQuestions()
                .stream()
                .filter(esq ->
                        esq.getQuestion() != null &&
                        language.equalsIgnoreCase(esq.getQuestion().getLanguage())
                )
                .map(esq -> {
                    try {
                        return new ExamSetQuestionsDTO(esq);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                })
                .toList();
    }

    public JSONObject toJson() throws JSONException {
        JSONObject obj = new JSONObject();
        obj.put("question_set_id", set_id);

        JSONArray qArray = new JSONArray();
        for (ExamSetQuestionsDTO q : questions) {
            qArray.put(q.toJson());
        }

        obj.put("question", qArray);
        return obj;
    }
}
