package com.employee.dto;

import com.employee.enums.BloodGroup;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Employee Request DTO - Used for creating and updating employees")
public class EmployeeRequestDTO {

    @Schema(
            description = "Full name of the employee",
            example = "John Doe",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 1,
            maxLength = 100
    )
    @NotBlank(message = "Name is Required")
    private String empName;

    @Schema(
            description = "Email address of the employee",
            example = "john.doe@company.com",
            requiredMode = Schema.RequiredMode.REQUIRED,
            pattern = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"
    )
    @NotBlank(message = "Email is Required")
    private String empEmail;

    @Schema(
            description = "Indian mobile number (10 digits starting with 6-9)",
            example = "9876543210",
            requiredMode = Schema.RequiredMode.REQUIRED,
            pattern = "^[6-9]\\d{9}$"
    )
    @NotBlank(message = "Contact No is Required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian mobile number")
    private String contactNo;

    @Schema(
            description = "Residential address of the employee",
            example = "123 Main Street, Mumbai - 400001",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Address is Required")
    private String address;

    @Schema(
            description = "Monthly salary of the employee",
            example = "50000.00",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minimum = "0.01"
    )
    @NotNull(message = "Salary is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    private BigDecimal salary;

    @Schema(
            description = "Date of birth (format: dd-MMM-yyyy)",
            example = "15-Aug-1990",
            requiredMode = Schema.RequiredMode.REQUIRED,
            pattern = "dd-MMM-yyyy"
    )
    @NotNull(message = "BirthDate is Required")
    @Past(message = "Birth date must be in the past")
    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd-MMM-yyyy")
    private LocalDate birthDate;

    @Schema(
            description = "Blood group of the employee",
            example = "O_POSITIVE",
            requiredMode = Schema.RequiredMode.REQUIRED,
            allowableValues = {"A_POSITIVE", "A_NEGATIVE", "B_POSITIVE", "B_NEGATIVE",
                    "AB_POSITIVE", "AB_NEGATIVE", "O_POSITIVE", "O_NEGATIVE"}
    )
    @NotNull(message = "Blood Group is required")
    private BloodGroup bloodGroup;

}
