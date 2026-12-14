package in.student.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name="last_name", length = 50)
    private String lastName;

    @Column(unique = true, nullable = false, length = 100)
    @Email
    private String email;

    @Column(unique = true, nullable = false, length = 15)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private Address address;

    @Column(nullable = false,name = "created_at",updatable = false)
    private Instant createdAt;

    @Column(nullable = false,name = "updated_at")
    private Instant updatedAt;

    @OneToMany( fetch = FetchType.LAZY ,mappedBy = "student")
    private  List<Enrollment> enrollments;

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

}
