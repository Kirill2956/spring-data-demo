package com.example.springdatabasicdemo.presentation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.format.DateTimeParseException;

/**
 * Глобальный обработчик исключений
 * Обрабатывает ошибки, возникающие в контроллерах
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Обработка исключения NotFoundException (404)
     * Возникает, когда не удалось найти объект
     */
    @ResponseBody
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    String notFoundHandler(NotFoundException ex) {
        return ex.getMessage();
    }

    /**
     * Обработка исключения HttpMessageNotReadableException (400)
     * Возникает при ошибке в JSON-файле
     */
    @ResponseBody
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    String badRequestHandler() {
        return "You made a mistake in JSON";
    }

    /**
     * Обработка исключения HttpRequestMethodNotSupportedException (405)
     * Возникает при использовании неподдерживаемого HTTP метода
     */
    @ResponseBody
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    String methodNotAllowedHandler() {
        return "You made a mistake in the HTTP method";
    }

    /**
     * Обработка исключения MethodArgumentTypeMismatchException (400)
     * Возникает при ошибке в HTTP запросе
     */
    @ResponseBody
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    String httpErrorHandler() {
        return "You made a mistake in the HTTP request";
    }

    /**
     * Обработка исключения DateTimeParseException (500)
     * Возникает при ошибке парсинга даты
     */
    @ResponseBody
    @ExceptionHandler(DateTimeParseException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    String internalServerErrorHandler() {
        return "Sorry! My bad!";
    }
}
