package com.example.student.dto;

import com.example.student.dto.base.BaseDto;
import lombok.Data;
import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
public class StudentDto extends BaseDto {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Code is required")
    private String code;

    @NotNull(message = "Date of birth is required")
    private LocalDate dob;
    private String phoneNumber;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Address is required")
    private String address;
}
