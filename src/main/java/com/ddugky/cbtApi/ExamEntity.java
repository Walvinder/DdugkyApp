package com.ddugky.cbtApi;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@ToString(exclude = {"sets", "files"})
@Table(
        name = "exam_creation",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"userType", "courseType", "state", "rseti", "batch", "dateOfExam"})
        }
)
public class ExamEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userType;

    @Column(nullable = false)
    private String courseType;

    @Column(nullable = false)
    private String state;

    @Column(nullable = false)
    private String rseti;

    @Column(nullable = false)
    private String batch;

    @Column(nullable = false)
    private LocalDateTime dateOfExam;
    
    @Column(nullable = false)
    private String lang;

    @CreationTimestamp
    @Column(name = "created_on", updatable = false)
    private LocalDateTime createdOn;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "exam_files",
            joinColumns = @JoinColumn(name = "exam_id"),
            inverseJoinColumns = @JoinColumn(name = "file_id")
    )
    private List<FileEntity_Verified> files;  // Linking file IDs

    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL)
    private List<ExamSet> sets = new ArrayList<>(); // Linking Sets

    public ExamEntity() {
    }

    public ExamEntity(ExamRequestDTO q, List<FileEntity_Verified> files) {
        this.userType = q.getUserType();
        this.courseType = q.getCourseType();
        this.state = q.getState();
        this.rseti = q.getRseti();
        this.batch = q.getBatch();
        this.dateOfExam = q.getDateOfExam();
        this.files = files;
        this.lang = q.getLang();
    }

        
}
