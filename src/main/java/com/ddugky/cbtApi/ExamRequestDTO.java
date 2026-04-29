package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class ExamRequestDTO {
    private long id;
    private String userType;
    private String courseType;
    private String state;
    private String rseti;
    private String batch;
    private LocalDateTime dateOfExam;
    private List<Long> fileIds;
    private String lang;

    public ExamRequestDTO(){}

    }
