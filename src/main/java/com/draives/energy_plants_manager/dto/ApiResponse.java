package com.draives.energy_plants_manager.dto;

public class ApiResponse<T> {
  private T data;
  private String status;

  public ApiResponse() {
  }

  public ApiResponse(T data, String status) {
    this.data = data;
    this.status = status;
  }

  public static <T> ApiResponse<T> success(T data) {
    return new ApiResponse<>(data, "success");
  }

  public static <T> ApiResponse<T> error(String message) {
    return new ApiResponse<>(null, "error");
  }

  public T getData() {
    return data;
  }

  public void setData(T data) {
    this.data = data;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }
}
