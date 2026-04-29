package com.ddugky.cbtApi;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "exam_set")
@Data
@ToString(exclude = {"exam"})
public class ExamSet {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "exam_id", nullable = false)
    private ExamEntity exam;

    @Column
    String set_id;
    
    @Column
    String paper_code;
    
    @Column
    String candidate_id;

    /*@ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "examset_questions",
            joinColumns =  @JoinColumn(name = "exam_set_id"),
            inverseJoinColumns = @JoinColumn(name = "question_id")
    )
    @OrderColumn(name = "question_order")
    private List<FileEntity_Verified> questions = new ArrayList<>();*/
    @OneToMany(
            mappedBy = "examSet",
            cascade = CascadeType.ALL,
            orphanRemoval = true
        )
        @OrderBy("questionOrder ASC")
        private List<ExamSetQuestion> examSetQuestions = new ArrayList<>();
    
    @Transient
    public List<FileEntity_Verified> getQuestions() {
        return examSetQuestions
                .stream()
                .map(ExamSetQuestion::getQuestion)
                .toList();
    }
}