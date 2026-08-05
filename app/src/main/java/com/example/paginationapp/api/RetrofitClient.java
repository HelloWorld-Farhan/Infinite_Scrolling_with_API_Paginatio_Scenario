package com.example.paginationapp.api;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static Retrofit myRetrofit = null;

    public static ApiService getInstance() {
        if (myRetrofit == null) {
            // attach our fake api interceptor
            OkHttpClient httpClient = new OkHttpClient.Builder()
                    .addInterceptor(new FakeApiInterceptor())
                    .build();

            myRetrofit = new Retrofit.Builder()
                    .baseUrl("https://fake.url/") // doesn't matter because of interceptor
                    .client(httpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return myRetrofit.create(ApiService.class);
    }
}
