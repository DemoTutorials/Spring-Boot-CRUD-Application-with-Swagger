package com.employee.exception.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import java.time.LocalDateTime;
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Standard error response format")
public class ErrorResponse<T> {
    @Schema(description = "Success status of the operation", example = "false")
    private Boolean success;

    @Schema(description = "Response message", example = "Employee Not Found with ID: 999")
    private String message;

    @Schema(description = "HTTP status code", example = "NOT_FOUND")
    private HttpStatus httpStatus;

    @Schema(description = "Timestamp of the error", example = "2024-01-15T10:30:45.123")
    private LocalDateTime localDateTime;

    @Schema(description = "Additional data (if any)")
    private T data;

    @Schema(description = "Error details", example = "Employee not found")
    private String error;

    public ErrorResponse() {
    }

    public ErrorResponse(Boolean success, String message, HttpStatus httpStatus, T data) {
        this.success = success;
        this.message = message;
        this.httpStatus = httpStatus;
        this.localDateTime= LocalDateTime.now();
        this.data = data;
    }

    public ErrorResponse(Boolean success, String message, HttpStatus httpStatus, String error) {
        this.success = success;
        this.message = message;
        this.httpStatus = httpStatus;
        this.localDateTime= LocalDateTime.now();
        this.error = error;
    }

    public static <T>ErrorResponse<T> success(T data,String message){
        return new ErrorResponse<>(true,message,HttpStatus.OK,data);
    }

    public static <T>ErrorResponse<T> create(T data,String message){
        return new ErrorResponse<>(true,message,HttpStatus.CREATED,data);
    }

    public static <T>ErrorResponse<T> error(String message,HttpStatus httpStatus){
        return new ErrorResponse<>(false,message,httpStatus,message);
    }
}
