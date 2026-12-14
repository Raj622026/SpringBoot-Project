package in.raj.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStudentRequestDto {
    private String name;
    private Integer age;
    private Integer rollNo;
    private String subject;
}
