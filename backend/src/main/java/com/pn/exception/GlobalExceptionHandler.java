package com.pn.exception;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice @Slf4j
public class GlobalExceptionHandler {
    record ApiError(int status, String error, Object message, long timestamp){}
    private ResponseEntity<ApiError> err(HttpStatus s, Object msg){
        return ResponseEntity.status(s).body(new ApiError(s.value(),s.getReasonPhrase(),msg,System.currentTimeMillis()));
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handle(ResourceNotFoundException e){return err(HttpStatus.NOT_FOUND,e.getMessage());}
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handle(BadRequestException e){return err(HttpStatus.BAD_REQUEST,e.getMessage());}
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiError> handle(UnauthorizedException e){return err(HttpStatus.FORBIDDEN,e.getMessage());}
    @ExceptionHandler(InvalidStatusTransitionException.class)
    public ResponseEntity<ApiError> handle(InvalidStatusTransitionException e){return err(HttpStatus.CONFLICT,e.getMessage());}
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiError> handle(AccessDeniedException e){return err(HttpStatus.FORBIDDEN,"Access denied");}
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handle(MethodArgumentNotValidException e){
        Map<String,String> errs=new LinkedHashMap<>();
        e.getBindingResult().getAllErrors().forEach(err->{
            String f=err instanceof FieldError fe?fe.getField():"global";
            errs.put(f,err.getDefaultMessage());
        });
        return err(HttpStatus.BAD_REQUEST,errs);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handle(Exception e){
        log.error("Unhandled exception",e);
        return err(HttpStatus.INTERNAL_SERVER_ERROR,"An internal error occurred");
    }
}
