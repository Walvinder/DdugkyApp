package com.ddugky.cbtApi;

import java.math.BigDecimal;

public interface ExamQuestionLangProjection {
	 Integer getQuestionOrder();
	    BigDecimal getMarkPerQs();
	    String getSetId();
	    Long getBaseQuestionId();
	    Long getQuestionId();
	    String getQId();
	    String getFileId();
	    String getQuestion();
	    String getOption1();
	    String getOption2();
	    String getOption3();
	    String getOption4();
	    String getAnsKey();

}
