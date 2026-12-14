package in.student.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "course_name",length = 100,nullable = false)
    private String courseName;
    @Column(name="course_code",unique = true,nullable = false,length = 20)
    private String courseCode;

    @Column(length = 500)
    private String description;

    private Integer durationInMonths;

    @Column(nullable = false)
    private Double fees;

    @Column(nullable = false)
    private Integer maxStudents;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 10)
    private CourseStatus status;

    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;


    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        createdAt=now;
        updatedAt=now;
    }
    @PreUpdate
    protected void onUpdate(){
        updatedAt=Instant.now();
    }


    @OneToMany(fetch = FetchType.LAZY,mappedBy = "course")
    private List<Enrollment> enrollments;


}
