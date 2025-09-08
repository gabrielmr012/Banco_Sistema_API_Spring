package com.StudyProject.Rinha_de_BackEnd.exceptions;

import java.time.LocalDateTime;

public class StandardError {
    
    private LocalDateTime timestamp;
    private Integer statusHttp;
    private String message;
    private String path;

    public StandardError(LocalDateTime timestamp, Integer statusHttp, String message, String path){
        this.timestamp = timestamp;
        this.statusHttp = statusHttp;
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Integer getStatusHttp() {
        return statusHttp;
    }

    public void setStatusHttp(Integer statusHttp) {
        this.statusHttp = statusHttp;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

}
