package com.example.paginationapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.paginationapp.R;
import com.example.paginationapp.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final int TYPE_NORMAL = 0;
    private final int TYPE_LOADER = 1;

    private List<User> itemList = new ArrayList<>();
    private boolean isLoaderVisible = false;

    public void setList(List<User> list) {
        this.itemList = new ArrayList<>(list);
        notifyDataSetChanged();
    }

    // append null to show the loading bar
    public void showLoader() {
        if (!isLoaderVisible) {
            isLoaderVisible = true;
            itemList.add(null);
            notifyItemInserted(itemList.size() - 1);
        }
    }

    public void hideLoader() {
        if (isLoaderVisible) {
            isLoaderVisible = false;
            int pos = itemList.size() - 1;
            if (pos >= 0 && itemList.get(pos) == null) {
                itemList.remove(pos);
                notifyItemRemoved(pos);
            }
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (position == itemList.size() - 1 && isLoaderVisible) {
            return TYPE_LOADER;
        }
        return TYPE_NORMAL;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_NORMAL) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
            return new UserVH(v);
        } else {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_loading, parent, false);
            return new LoaderVH(v);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof UserVH) {
            User u = itemList.get(position);
            UserVH vh = (UserVH) holder;
            vh.tvId.setText("ID: " + u.getId());
            vh.tvName.setText(u.getName());
        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    static class UserVH extends RecyclerView.ViewHolder {
        TextView tvId, tvName;
        public UserVH(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.textId);
            tvName = itemView.findViewById(R.id.textName);
        }
    }

    static class LoaderVH extends RecyclerView.ViewHolder {
        ProgressBar loader;
        public LoaderVH(@NonNull View itemView) {
            super(itemView);
            loader = itemView.findViewById(R.id.progressBar);
        }
    }
}
