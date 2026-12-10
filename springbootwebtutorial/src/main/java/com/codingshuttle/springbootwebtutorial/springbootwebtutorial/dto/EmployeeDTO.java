package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto;

import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class EmployeeDTO {
    private Long id;
    @NotBlank(message="Name is required")
    @Size(min=1,max=16,message="Number of characters should be 16")
    private String name;
    @Email(message="Email should be valid")
    private String email;
    @Max(value=80,message="age cannot be greater than 80")
    private Integer age;
    @NotBlank
//
    @EmployeeRoleValidation
    private String role;
    @PastOrPresent(message="The date should be past")
    private LocalDate dateOfJoining;
    @JsonProperty("isActive")
    @AssertTrue(message="employee should be active")
    private Boolean isActive;
    @Digits(integer=6,fraction=2)
    @DecimalMax(value="100.50")
    private Double Salary;


}
