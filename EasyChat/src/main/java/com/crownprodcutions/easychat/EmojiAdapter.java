package com.crownprodcutions.easychat;

import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class EmojiAdapter extends RecyclerView.Adapter<EmojiAdapter.EmojiViewHolder> {

    public interface OnEmojiClickListener {
        void onEmojiClick(String emoji);
    }

    private final String[] emojis;
    private final OnEmojiClickListener listener;

    public EmojiAdapter(String[] emojis, OnEmojiClickListener listener) {
        this.emojis = emojis;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EmojiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        TextView textView = new TextView(parent.getContext());
        textView.setTextSize(26);
        textView.setGravity(Gravity.CENTER);

        int size = (int) (48 * parent.getContext().getResources().getDisplayMetrics().density);
        textView.setLayoutParams(new RecyclerView.LayoutParams(size, size));

        return new EmojiViewHolder(textView);
    }

    @Override
    public void onBindViewHolder(@NonNull EmojiViewHolder holder, int position) {
        holder.textView.setText(emojis[position]);
        holder.textView.setOnClickListener(v -> listener.onEmojiClick(emojis[position]));
    }

    @Override
    public int getItemCount() {
        return emojis.length;
    }

    static class EmojiViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        EmojiViewHolder(View itemView) {
            super(itemView);
            textView = (TextView) itemView;
        }
    }
}