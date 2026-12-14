package in.student.dto;

import in.student.entity.Address;
import in.student.entity.Gender;

import java.time.Instant;
import java.time.LocalDate;

public record StudentResponseDto(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        Gender gender,
        LocalDate dateOfBirth,
        Address address,
        Instant createdAt,
        Instant updatedAt
) {
}
