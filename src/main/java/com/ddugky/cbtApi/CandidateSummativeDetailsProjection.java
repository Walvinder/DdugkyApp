package com.ddugky.cbtApi;

import java.time.LocalDate;

public interface CandidateSummativeDetailsProjection {

    Integer getBatchId();
    Integer getCourseId();
    String getCourseName();
    String getEntryType();
    LocalDate getStartDate();
    LocalDate getEndDate();
    String getOrgId();
    String getHrId();
}