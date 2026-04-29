package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

@Data
@MappedSuperclass
public abstract class FileEntity_Base {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "q_id")
    private String q_id;

    @Column(name = "file_id")
    private String file_id;

    @Column(name = "user_role")
    private String user_role;

    @Column(name = "qp_code")
    private String qp_code;

    @Column(name = "qp_name")
    private String qp_name;

    @Column(name = "level_name")
    private String level_name;

    @Column(name = "level_code")
    private String level_code;

    @Column(name = "language")
    private String language;

    @Column(name = "question")
    private String question;

    @Column(name = "option1")
    private String option1;

    @Column(name = "option2")
    private String option2;

    @Column(name = "option3")
    private String option3;

    @Column(name = "option4")
    private String option4;

    @Column(name = "ans_key")
    private String ans_key;

    @Column(name = "role_id")
    private String role_id;

    @Column(name = "date_used")
    private LocalDateTime date_used;

    @Column(name = "hash_key_1")
    private String hash_key_1;

    @Column(name = "hash_key_2")
    private String hash_key_2;
    
    @Column(name = "nos_code")
    private String nos_code;
    
    @Column(name = "created_on")
    private LocalDateTime created_on;

}
