package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.ViewHolder> {

    private final List<Affirmation> items;

    AffirmationAdapter(List<Affirmation> items) {
        this.items = items;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView text;

        ViewHolder(View view) {
            super(view);
            image = view.findViewById(R.id.itemImage);
            text = view.findViewById(R.id.itemText);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Affirmation item = items.get(position);
        holder.image.setImageResource(item.imageId);
        holder.text.setText(item.textId);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}