package com.demo.employeemanagemnet.util;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

@Configuration
public class HttpStatusCode {

    public HttpStatus getHttpStatusFromCode(String statusCode) {
        return switch (statusCode) {
            case "200 OK" -> HttpStatus.OK;
            case "201 CREATED" -> HttpStatus.CREATED;
            case "400 BAD_REQUEST" -> HttpStatus.BAD_REQUEST;
            case "404 NOT_FOUND" -> HttpStatus.NOT_FOUND;
            case "409 CONFLICT" -> HttpStatus.CONFLICT;
            case "500 INTERNAL_SERVER_ERROR" -> HttpStatus.INTERNAL_SERVER_ERROR;
            default -> HttpStatus.OK;
        };
    }
}