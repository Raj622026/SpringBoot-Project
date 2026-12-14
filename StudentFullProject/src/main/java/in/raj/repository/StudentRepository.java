package in.raj.repository;

import in.raj.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
    boolean existsByEmail(String  email);

    List<Student> findByDeletedIsFalse();

    Optional<Student> findByIdAndDeletedIsFalse(Long id);
}
