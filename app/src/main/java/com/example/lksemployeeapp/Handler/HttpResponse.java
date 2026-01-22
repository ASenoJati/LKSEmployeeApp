package com.example.lksemployeeapp.Handler;

public class HttpResponse {
    private Integer code;
    private String responseData;

    public HttpResponse(Integer code, String responseData) {
        this.code = code;
        this.responseData = responseData;
    }

    public Integer getCode() {
        return code;
    }

    public String getResponseData() {
        return responseData;
    }
}
