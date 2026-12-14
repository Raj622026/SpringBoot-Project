package in.student.dto;

import jakarta.validation.constraints.*;

public record CourseRequestDto(
        @NotBlank(message = "Course name is required")@Size(max=100,
                message = "Course name must not exceed 100 characters")
        String courseName,
        @NotBlank(message = "Course Code is required")
        @Size(max=20,message = "Course Code is not exceed 20 char")
        String courseCode,
       @Size(max = 500,message = "max 500 charaters")
        String description,
        @Positive(message = "Duration must be greater than zero")
        Integer durationInMonth,
        @PositiveOrZero(message = "Fees cannot be negative")
        @NotBlank(message = "Fees is required")
        Double fees,
        @NotNull(message = "Max Student is required")
        @Positive(message = "Max students must be greater than zero")
        Integer maxStudents
) {
}
