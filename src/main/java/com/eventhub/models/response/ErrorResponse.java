package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorResponse {
    private boolean success;
    private String error;
    private List<ErrorDetail> details;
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
    public List<ErrorDetail> getDetails(){
        return details;
    }
    public void setDetails(List<ErrorDetail> details){
        this.details=details;
    }
}
