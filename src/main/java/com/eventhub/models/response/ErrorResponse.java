package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorResponse {
    private boolean success;
    private String error;

    public boolean isSuccess(){
        return success;
    }
    public void setSuccess(boolean success){
        this.success=success;
    }
    public String getError(){
        return error;
    }
    public void setError(String error){
        this.error=error;
    }
}
