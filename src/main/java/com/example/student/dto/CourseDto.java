package com.example.student.dto;

import com.example.student.dto.base.BaseDto;
import lombok.Data;
import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
public class CourseDto extends BaseDto {
    @NotBlank(message = "Course's name is required")
    private String name;

    @NotBlank(message = "Code is required")
    private String code;

    private String desc;

    @Min(value = 1, message = "Credit must be at least 1")
    private Integer credit;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

}

