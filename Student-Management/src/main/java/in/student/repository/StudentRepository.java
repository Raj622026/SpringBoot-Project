package in.student.repository;

import in.student.entity.Student;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {

    boolean existsByEmail(@Email(message = "Enter valid email address") @NotBlank(message = "email is required") String email);
}
