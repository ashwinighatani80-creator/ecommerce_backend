package com.ecommerce.flipcart.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto<T>{
    private String message;
    private boolean success;
    private T data;
    private int statusCode;

    public ResponseDto(String message,T data) {
        this.message = message;
        this.success=true;
        this.data = data;
        this.setStatusCode(HttpStatus.OK.value());

    }
    public static <T> ResponseDto<T> success(String message, T data) {
        return new ResponseDto<>(message,  true,data, HttpStatus.OK.value());
    }

    // Resource created response (HTTP 201)
    public static <T> ResponseDto<T> created(String message, T data) {
        return new ResponseDto<>(message, true,  data,HttpStatus.CREATED.value());
    }

    // No content response (HTTP 204)
    public static ResponseDto<Void> noContent(String message) {
        return new ResponseDto<>(message,  true, null,HttpStatus.NO_CONTENT.value());
    }

    // Error response (custom status)
    public static <T> ResponseDto<T> error(String message,int  status) {
        return new ResponseDto<>(message,  false, null,status);
    }

    public static <T> ResponseDto<T> badRequest(String message) {
        return new ResponseDto<>(message,  false, null,HttpStatus.BAD_REQUEST.value());
    }

}
