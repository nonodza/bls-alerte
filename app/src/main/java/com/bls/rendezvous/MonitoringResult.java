package com.bls.rendezvous;

public class MonitoringResult {

    public enum Status {

        AVAILABLE,
        NO_APPOINTMENT,
        WEBSITE_OK,
        WEBSITE_UNAVAILABLE,
        ACCESS_BLOCKED,
        TOO_MANY_REQUESTS,
        SERVER_ERROR,
        CONNECTION_ERROR,
        UNKNOWN_ERROR
    }

    private final Status status;
    private final int httpCode;
    private final String message;
    private final long responseTime;

    public MonitoringResult(
            Status status,
            int httpCode,
            String message,
            long responseTime
    ) {
        this.status = status;
        this.httpCode = httpCode;
        this.message = message;
        this.responseTime = responseTime;
    }

    public Status getStatus() {
        return status;
    }

    public int getHttpCode() {
        return httpCode;
    }

    public String getMessage() {
        return message;
    }

    public long getResponseTime() {
        return responseTime;
    }
}
