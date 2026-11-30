package de.hawlandshut.pluto27_ukw;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

import de.hawlandshut.pluto27_ukw.model.Post;

public class CustomAdapter extends RecyclerView.Adapter {

    public static ArrayList<Post> mPostList = new ArrayList<Post>();

    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.post_view, parent, false);
        return new CustomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Post post = mPostList.get(position);
        ((CustomViewHolder) holder).mLine1.setText(post.title + " (" + post.createdAt +")");
        ((CustomViewHolder) holder).mLine2.setText(post.body);
    }

    @Override
    public int getItemCount() {
        return mPostList.size();
    }
}