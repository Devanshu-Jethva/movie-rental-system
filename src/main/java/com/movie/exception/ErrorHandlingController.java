package com.movie.exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.movie.dto.GenericResponseHandlers;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice(basePackages = "com.movie")
public class ErrorHandlingController {

	/**
	 * Central exception handler and generate common custom response
	 *
	 * @param request
	 * @param exception
	 * @return
	 */
	@ExceptionHandler(Throwable.class)
	@ResponseBody
	ResponseEntity<Object> handleControllerException(final HttpServletRequest request, final Throwable exception) {
		HttpStatus status = null;
		String message;

		StringBuffer requestedURL = request.getRequestURL();
		log.info("Requested URL:{}", requestedURL);
		log.error("exception : {}", exception);

		if (exception instanceof BaseException baseException) {
			status = baseException.getStatus();
			message = baseException.getMessage();
		} else if (exception instanceof MethodArgumentNotValidException methodArgumentNotValidException) {
			message = methodArgumentNotValidException.getBindingResult().getFieldErrors().stream()
					.map(FieldError::getDefaultMessage).collect(Collectors.joining(","));
			status = HttpStatus.BAD_REQUEST;
		} else if (exception instanceof MissingServletRequestParameterException
				|| exception instanceof MissingRequestHeaderException
				|| exception instanceof HttpMessageNotReadableException) {
			status = HttpStatus.INTERNAL_SERVER_ERROR;
			message = exception.getMessage();
		} else if (exception instanceof MethodArgumentTypeMismatchException) {
			status = HttpStatus.INTERNAL_SERVER_ERROR;
			message = "Argument mis matched";
		} else if (exception instanceof ObjectOptimisticLockingFailureException) {
			status = HttpStatus.INTERNAL_SERVER_ERROR;
			message = "Something went wrong. Please try again";
		} else {
			status = HttpStatus.INTERNAL_SERVER_ERROR;
			message = "Something went wrong.";
		}
		return new GenericResponseHandlers.Builder().setStatus(status).setMessage(message).create();
	}

}
