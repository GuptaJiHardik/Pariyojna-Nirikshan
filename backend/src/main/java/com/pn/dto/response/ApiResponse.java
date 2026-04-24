package com.pn.dto.response;
public record ApiResponse<T>(boolean success, String message, T data) {
    public static <T> ApiResponse<T> ok(T data){ return new ApiResponse<>(true,"Success",data); }
    public static <T> ApiResponse<T> ok(String msg, T data){ return new ApiResponse<>(true,msg,data); }
    //public static ApiResponse<Void> ok(String msg){ return new ApiResponse<>(true,msg,null); }
}
