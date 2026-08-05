package com.example.paginationapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.paginationapp.model.User;
import com.example.paginationapp.model.ApiResponse;
import com.example.paginationapp.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class UserViewModel extends ViewModel {
    private UserRepository repo;

    private MutableLiveData<List<User>> userList = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<Boolean> loadingState = new MutableLiveData<>(false);
    private MutableLiveData<String> errorMsg = new MutableLiveData<>();

    private int pageNum = 1;

    public UserViewModel() {
        repo = new UserRepository();
        fetchData(true);
    }

    public void fetchData(boolean isFirstLoad) {
        if (loadingState.getValue() != null && loadingState.getValue()) {
            return; // don't fetch if already loading
        }

        if (isFirstLoad) {
            pageNum = 1;
        }

        loadingState.setValue(true);

        MutableLiveData<ApiResponse> responseData = new MutableLiveData<>();
        MutableLiveData<String> tempError = new MutableLiveData<>();

        // calling repository
        repo.fetchUsersFromApi(pageNum, responseData, tempError);

        responseData.observeForever(res -> {
            loadingState.setValue(false);
            if (res != null) {
                List<User> current = userList.getValue();
                if (current == null || isFirstLoad) {
                    current = new ArrayList<>();
                }
                current.addAll(res.getUsers());
                userList.setValue(current);

                // increment page if we got next page
                if (res.getNextPage() != null) {
                    pageNum = res.getNextPage();
                }
            }
        });

        tempError.observeForever(err -> {
            loadingState.setValue(false);
            if (err != null) {
                errorMsg.setValue(err);
            }
        });
    }

    public void pullToRefresh() {
        fetchData(true);
    }

    public LiveData<List<User>> getUsers() {
        return userList;
    }

    public LiveData<Boolean> getLoadingState() {
        return loadingState;
    }

    public LiveData<String> getErrorMsg() {
        return errorMsg;
    }
}
