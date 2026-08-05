package com.example.paginationapp.api;

import com.example.paginationapp.model.ApiResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("/api/users")
    Call<ApiResponse> getUsersList(@Query("page") int p);
}
