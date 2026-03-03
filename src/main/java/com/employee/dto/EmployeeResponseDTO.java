package com.employee.dto;

import com.employee.enums.BloodGroup;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Employee Response DTO - Contains employee data returned to client")
public class EmployeeResponseDTO {
    @Schema(
            description = "Full name of the employee",
            example = "John Doe"
    )
    private String empName;

    @Schema(
            description = "Email address of the employee",
            example = "john.doe@company.com"
    )
    private String empEmail;

    @Schema(
            description = "Contact number of the employee",
            example = "9876543210"
    )
    private String contactNo;

    @Schema(
            description = "Residential address of the employee",
            example = "123 Main Street, Mumbai - 400001"
    )
    private String address;

    @Schema(
            description = "Monthly salary of the employee",
            example = "50000.00"
    )
    private BigDecimal salary;

    @Schema(
            description = "Date of birth (format: dd-MMM-yyyy)",
            example = "15-Aug-1990",
            pattern = "dd-MMM-yyyy"
    )
    @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd-MMM-yyyy")
    private LocalDate birthDate;

    @Schema(
            description = "Blood group of the employee",
            example = "O_POSITIVE"
    )
    private BloodGroup bloodGroup;

}
