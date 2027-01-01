package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

public class MeResponse {
    @JsonIgnoreProperties(ignoreUnknown = true)
    private boolean success;
    private CurrentUser user;

    public boolean isSuccess(){
        return success;
    }
    public void setSuccess(boolean success){
        this.success=success;
    }
    public CurrentUser getUser(){
        return user;
    }
    public void setUser(CurrentUser user){
        this.user=user;
    }

}
