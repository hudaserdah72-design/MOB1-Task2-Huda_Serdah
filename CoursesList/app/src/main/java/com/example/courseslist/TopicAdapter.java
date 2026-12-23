package com.example.courseslist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.ViewHolder> {

    private final List<Topic> items;

    TopicAdapter(List<Topic> items) {
        this.items = items;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name, count;

        ViewHolder(View view) {
            super(view);
            image = view.findViewById(R.id.topicImage);
            name = view.findViewById(R.id.topicName);
            count = view.findViewById(R.id.topicCount);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Topic item = items.get(position);
        holder.image.setImageResource(item.imageId);
        holder.name.setText(item.name);
        holder.count.setText(String.valueOf(item.count));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}