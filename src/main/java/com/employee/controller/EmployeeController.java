package com.employee.controller;

import com.employee.dto.EmployeeRequestDTO;
import com.employee.dto.EmployeeResponseDTO;
import com.employee.exception.error.ErrorResponse;
import com.employee.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
@Tag(name = "Employee Management", description = "Endpoints for managing employee records")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE
    @PostMapping
    @Operation(
            summary = "Create a new employee",
            description = "Creates a new employee record with the provided details"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Employee created successfully",
                    content = @Content(schema = @Schema(implementation = EmployeeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data - Validation failed",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Employee already exists with same email or contact",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<EmployeeResponseDTO> save(@Valid @RequestBody @Parameter(description = "Employee details to create", required = true)  EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.create(employeeRequestDTO));
    }

    // GET ALL Employees
    @GetMapping
    @Operation(
            summary = "Get all employees",
            description = "Retrieves a list of all active (non-deleted) employees"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved employee list",
                    content = @Content(schema = @Schema(implementation = EmployeeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No employees found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<List<EmployeeResponseDTO>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getAll());
    }

    // GET By ID
    @GetMapping("/{id}")
    @Operation(
            summary = "Get employee by ID",
            description = "Retrieves an employee by their unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved employee",
                    content = @Content(schema = @Schema(implementation = EmployeeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Employee not found with the provided ID",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<EmployeeResponseDTO> getById(@Parameter(description = "Employee ID", example = "1", required = true) @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.getById(id));
    }

    // UPDATE By ID
    @PutMapping("/{id}")
    @Operation(
            summary = "Update employee",
            description = "Completely updates an existing employee record"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Employee updated successfully",
                    content = @Content(schema = @Schema(implementation = EmployeeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Employee not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<EmployeeResponseDTO> update(@Parameter(description = "Employee ID", example = "1", required = true) @PathVariable Long id,@Valid @RequestBody @Parameter(description = "Updated employee details", required = true) EmployeeRequestDTO employeeRequestDTO){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.update(id,employeeRequestDTO));
    }

    // DELETE By ID
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete employee",
            description = "Soft deletes an employee (marks as deleted and inactive)"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Employee deleted successfully",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Employee not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Void> delete(@Parameter(description = "Employee ID", example = "1", required = true) @PathVariable Long id){
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Specific Fields Update By ID
    @PatchMapping("/{id}")
    @Operation(
            summary = "Partial update employee",
            description = "Partially updates specific fields of an employee record"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Employee partially updated successfully",
                    content = @Content(schema = @Schema(implementation = EmployeeResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid field or value provided",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Employee not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<EmployeeResponseDTO> patchUpdate(@Parameter(description = "Employee ID", example = "1", required = true) @PathVariable Long id, @RequestBody @Parameter(description = "Map of fields to update with their new values") Map<String,Object> updates){
        return ResponseEntity.status(HttpStatus.OK).body(employeeService.patchUpdate(id,updates));
    }

}
