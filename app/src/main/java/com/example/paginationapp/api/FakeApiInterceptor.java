package com.example.paginationapp.api;

import com.example.paginationapp.model.User;
import com.example.paginationapp.model.ApiResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class FakeApiInterceptor implements Interceptor {
    private Gson gson = new Gson();
    private int size = 20; // 20 items per page as requested

    @Override
    public Response intercept(Chain chain) throws IOException {
        try {
            // adding a delay so we can see the loading spinner
            Thread.sleep(1500);
        } catch (Exception e) {
            e.printStackTrace();
        }

        String reqUrl = chain.request().url().toString();
        int pageNum = 1;
        
        // try to get the page number from url
        if (reqUrl.contains("page=")) {
            String pStr = chain.request().url().queryParameter("page");
            if (pStr != null) {
                pageNum = Integer.parseInt(pStr);
            }
        }

        List<User> list = new ArrayList<>();
        int startingId = (pageNum - 1) * size + 1;
        
        for (int i = 0; i < size; i++) {
            list.add(new User(startingId + i, "User Name " + (startingId + i)));
        }

        // just keep incrementing page for infinite scrolling
        Integer next = pageNum + 1;
        ApiResponse res = new ApiResponse(list, next);

        String jsonString = gson.toJson(res);

        return new Response.Builder()
                .code(200)
                .message("success")
                .request(chain.request())
                .protocol(Protocol.HTTP_1_1)
                .body(ResponseBody.create(MediaType.parse("application/json"), jsonString))
                .addHeader("content-type", "application/json")
                .build();
    }
}
