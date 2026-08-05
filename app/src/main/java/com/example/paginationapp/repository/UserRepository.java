package com.example.paginationapp.repository;

import androidx.lifecycle.MutableLiveData;

import com.example.paginationapp.api.ApiService;
import com.example.paginationapp.api.RetrofitClient;
import com.example.paginationapp.model.ApiResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRepository {
    private ApiService service;

    public UserRepository() {
        service = RetrofitClient.getInstance();
    }

    // gets the users and posts value to livedata
    public void fetchUsersFromApi(int p, MutableLiveData<ApiResponse> success, MutableLiveData<String> fail) {
        service.getUsersList(p).enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> res) {
                if (res.isSuccessful() && res.body() != null) {
                    success.postValue(res.body());
                } else {
                    fail.postValue("Failed to get data");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                fail.postValue(t.getMessage());
            }
        });
    }
}
