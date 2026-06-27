package ra.demo.advice;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.demo.exception.BusinessException;
import ra.demo.exception.DuplicateResourceException;
import ra.demo.exception.InvalidRequestException;
import ra.demo.exception.ResourceNotFoundException;
import ra.demo.model.dto.response.ApiDataResponse;

import java.util.Map;
import java.util.TreeMap;

@RestControllerAdvice
public class APIControllerAdvice {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<Map<String, String>>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new TreeMap<>();

        for (FieldError fieldError : ex.getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Tham số không hợp lệ",
                null,
                errors,
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiDataResponse<String>> handleBusinessException(BusinessException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Lỗi xử lý nghiệp vụ",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ApiDataResponse<String>> handleInvalidRequestException(InvalidRequestException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Yêu cầu không hợp lệ",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiDataResponse<String>> handleDuplicateResourceException(DuplicateResourceException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Lỗi trùng lặp dữ liệu",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiDataResponse<String>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Lỗi không tìm thấy dữ liệu",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.NOT_FOUND
        ), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiDataResponse<String>> handleAccessDeniedException(AccessDeniedException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Không có quyền truy cập",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.FORBIDDEN
        ), HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiDataResponse<String>> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Dữ liệu đang được tham chiếu hoặc vi phạm ràng buộc cơ sở dữ liệu",
                null,
                ex.getMostSpecificCause().getMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiDataResponse<String>> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Lỗi không đúng dữ liệu",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiDataResponse<String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Lỗi sai tham số truyền tới",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiDataResponse<String>> handleBadCredentialsException(BadCredentialsException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Đăng nhập thất bại",
                null,
                "Tên đăng nhập hoặc mật khẩu không đúng",
                HttpStatus.UNAUTHORIZED
        ), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<ApiDataResponse<String>> handleDisabledException(DisabledException ex) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                false,
                "Đăng nhập thất bại",
                null,
                "Tài khoản đã bị khóa",
                HttpStatus.FORBIDDEN
        ), HttpStatus.FORBIDDEN);
    }
}
