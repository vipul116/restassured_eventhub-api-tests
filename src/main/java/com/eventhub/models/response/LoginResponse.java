package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginResponse {
  private boolean success;
  private String token;
  private User user;

  public boolean isSuccess(){
      return success;
  }
  public void setSuccess(boolean success){
      this.success=success;
  }
  public String getToken(){
      return token;
  }
  public void setToken(String token){
      this.token=token;
  }
  public User getUser(){
      return user;
  }
  public void setUser(User user){
      this.user=user;
  }
}
