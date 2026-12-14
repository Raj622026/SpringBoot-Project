package in.student.dto;

import in.student.entity.EnrollmentStatus;

import java.time.Instant;
import java.time.LocalDate;

public record EnrollmentResponseDto(
        Long id,
        Long studentId,
        String studentName,
        String studentEmail,
        Long courseId,
        String courseName,
        String courseCode,
        LocalDate enrollementDate,
        EnrollmentStatus status,
        Instant createdAt,
        Instant updatedAt

) {
}
