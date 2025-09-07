package com.example.springdatabasicdemo.presentation.exception;

/**
 * Исключение для случаев, когда объект не найден
 * Используется для возврата HTTP статуса 404
 */
public class NotFoundException extends RuntimeException {
    
    /**
     * Конструктор с сообщением об ошибке
     * @param message сообщение об ошибке
     */
    public NotFoundException(String message) {
        super(message);
    }
}


