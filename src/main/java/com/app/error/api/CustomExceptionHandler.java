package com.app.error.api;

import com.app.error.domain.dto.ApiResponseDTO;
import com.app.error.exception.MemberException;
import com.app.error.exception.MemberJoinException;
import com.app.error.exception.MemberLoginException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class CustomExceptionHandler {

    @ExceptionHandler(MemberException.class)
    protected ResponseEntity<ApiResponseDTO<Object>> memberExceptionHandler(MemberException e){
        HttpStatus httpStatus = HttpStatus.BAD_REQUEST;
        if(e instanceof MemberLoginException){
            httpStatus = HttpStatus.CONFLICT;
        }else if( e instanceof MemberJoinException){
            httpStatus = HttpStatus.UNAUTHORIZED;
        }
        return ResponseEntity.status(httpStatus).body(ApiResponseDTO.of(e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    protected ResponseEntity<ApiResponseDTO<Object>> exceptionHandler(Exception e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponseDTO.of("잘못된 요청입니다"));
    }

}
