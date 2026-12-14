package in.raj.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class CreateStudentResponseDto {
    private Long id;
    private String name;
    private Integer age;
    private String email;
    private Integer rollNo;
    private String subject;
    private String message;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
