package in.raj.CrudOperation.response;

import java.time.Instant;

public class ApiResponse<T> {
    private int statusCode;
    private Instant timeStamp;
    private String message;
    private  T data;

    public ApiResponse(int statusCode, Instant timeStamp, String message, T data) {
        this.statusCode = statusCode;
        this.timeStamp = timeStamp;
        this.message = message;
        this.data = data;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public Instant getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Instant timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
