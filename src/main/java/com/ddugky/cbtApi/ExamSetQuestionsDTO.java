package com.ddugky.cbtApi;

import java.math.BigDecimal;
import java.util.Arrays;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ExamSetQuestionsDTO {

    private final Long id;
    private final String language;
    private final String question;
    private final JSONObject options;
    private final BigDecimal marksPerQs;

    public ExamSetQuestionsDTO(ExamSetQuestion esq) throws JSONException {

        if (esq == null || esq.getQuestion() == null) {
            throw new IllegalArgumentException(
                "ExamSetQuestion or Question cannot be null"
            );
        }

        FileEntity_Verified q = esq.getQuestion();

        this.id = q.getId();
        this.language = q.getLanguage();
        this.question = q.getQuestion();
        this.marksPerQs = esq.getMarksPerQs();

        this.options = new JSONObject();
        this.options.put("A", q.getOption1());
        this.options.put("B", q.getOption2());
        this.options.put("C", q.getOption3());
        this.options.put("D", q.getOption4());
    }

    public JSONObject toJson() throws JSONException {

        JSONObject obj = new JSONObject();
        obj.put("question_id", id);
        obj.put("language", language);
        obj.put("question_value", question);

        // ✅ NEW COLUMN exposed here
        obj.put("marks_per_qs", marksPerQs);

        JSONArray formattedOptions = new JSONArray();
        for (String key : Arrays.asList("A", "B", "C", "D")) {
            JSONObject optionPair = new JSONObject();
            optionPair.put("option_key", key);
            optionPair.put("option_value", options.optString(key, ""));
            formattedOptions.put(optionPair);
        }

        obj.put("option", formattedOptions);
        return obj;
    }
}
