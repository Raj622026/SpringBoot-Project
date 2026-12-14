package in.student.dto;

import in.student.entity.Address;
import in.student.entity.Gender;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record StudentRequestDto (
        @NotBlank(message = "First name is required")
        @Size(max = 50,min = 2,message = "First name cannot exceed 50 characters ")
        String firstName,
        @Size(max = 50,message = "LastName cannot exceed 50 characters")
        String lastName,
        @Email(message = "Enter valid email address")
        @NotBlank(message = "email is required")
        String email,
        @NotBlank(message = "Phone is required")
        @Pattern(regexp = "^[0-9]{10}$",message = "Phone number must contain exactly 10 digits")
        String phone,
        @NotNull(message = "Date of Birth is required")
        @Past(message = "Date of Birth must be the past")
        LocalDate dateOfBirth,
        @NotNull(message = "Gender is required")
        Gender gender,
        @NotNull(message = "Address is required")
        Address address


){

}
