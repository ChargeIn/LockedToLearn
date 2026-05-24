package com.flop.lockedtolearn.activity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.flop.lockedtolearn.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordListAdapter extends RecyclerView.Adapter<WordListAdapter.WordListViewHolder> {

    private List<Map.Entry<String, String>> items;

    public WordListAdapter(HashMap<String, String> items) {
        this.items = new ArrayList<>(items.entrySet());
        this.items.sort(Map.Entry.comparingByKey());
    }

    public void addItem(HashMap<String, String> items, String addedKey) {
        this.items = new ArrayList<>(items.entrySet());
        this.items.sort(Map.Entry.comparingByKey());

        int i = 0;

        for (var entry : this.items) {
            if (entry.getKey().equals(addedKey)) {
                break;
            }
            i++;
        }

        this.notifyItemInserted(i);
    }

    @NonNull
    @Override
    public WordListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.word_pair, parent, false);
        return new WordListViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WordListViewHolder holder, int position) {
        Map.Entry<String, String> item = this.items.get(position);

        holder.word.setText(item.getKey());
        holder.translation.setText(item.getValue());
    }

    @Override
    public int getItemCount() {
        return this.items.size();
    }

    static class WordListViewHolder extends RecyclerView.ViewHolder {
        TextView word;
        TextView translation;

        public WordListViewHolder(@NonNull View itemView) {

            super(itemView);

            this.word = itemView.findViewById(R.id.word_pair_word);
            this.translation = itemView.findViewById(R.id.word_pair_translation);
        }
    }
}