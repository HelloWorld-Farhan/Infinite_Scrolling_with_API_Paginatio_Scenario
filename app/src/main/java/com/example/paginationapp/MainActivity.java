package com.example.paginationapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paginationapp.adapter.UserAdapter;
import com.example.paginationapp.databinding.ActivityMainBinding;
import com.example.paginationapp.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private UserViewModel viewModel;
    private UserAdapter myAdapter;
    private boolean isFetching = false;
    // to check if we hit the end
    private boolean endOfList = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(UserViewModel.class);
        myAdapter = new UserAdapter();

        LinearLayoutManager manager = new LinearLayoutManager(this);
        binding.recyclerView.setLayoutManager(manager);
        binding.recyclerView.setAdapter(myAdapter);

        // handle pull to refresh
        binding.swipeRefreshLayout.setOnRefreshListener(() -> {
            viewModel.pullToRefresh();
        });

        // scroll listener for infinite scroll
        binding.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView rv, int dx, int dy) {
                super.onScrolled(rv, dx, dy);
                int visibleCount = manager.getChildCount();
                int totalCount = manager.getItemCount();
                int firstVisible = manager.findFirstVisibleItemPosition();

                // if we aren't loading and haven't reached the last page yet
                if (!isFetching && !endOfList) {
                    // check if we are at the bottom
                    if ((visibleCount + firstVisible) >= totalCount && firstVisible >= 0) {
                        viewModel.fetchData(false);
                    }
                }
            }
        });

        setupObservers();
    }

    private void setupObservers() {
        viewModel.getUsers().observe(this, data -> {
            binding.swipeRefreshLayout.setRefreshing(false);
            myAdapter.setList(data);
        });

        viewModel.getLoadingState().observe(this, loading -> {
            isFetching = loading;
            if (loading) {
                if (myAdapter.getItemCount() > 0) {
                    myAdapter.showLoader();
                } else {
                    binding.swipeRefreshLayout.setRefreshing(true);
                }
            } else {
                myAdapter.hideLoader();
                binding.swipeRefreshLayout.setRefreshing(false);
            }
        });

        viewModel.getErrorMsg().observe(this, err -> {
            binding.swipeRefreshLayout.setRefreshing(false);
            myAdapter.hideLoader();
            if (err != null && !err.isEmpty()) {
                Toast.makeText(this, err, Toast.LENGTH_LONG).show();
            }
        });

    }
}
