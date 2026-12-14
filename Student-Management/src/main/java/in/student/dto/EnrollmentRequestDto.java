package in.student.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EnrollmentRequestDto(
        @NotNull(message = "Student id is required")
        @Positive(message = "Student id must be positive")
        Long studentId,

        @NotNull(message = "Course id is required")
        @Positive(message = "Course Id must be positive")
        Long courseId

) {
}