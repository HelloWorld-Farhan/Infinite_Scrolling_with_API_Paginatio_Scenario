package com.example.paginationapp.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ApiResponse {
    @SerializedName("users")
    private List<User> users;

    @SerializedName("nextPage")
    private Integer nextPage;

    public ApiResponse(List<User> users, Integer nextPage) {
        this.users = users;
        this.nextPage = nextPage;
    }

    public List<User> getUsers() {
        return users;
    }

    public Integer getNextPage() {
        return nextPage;
    }
}
