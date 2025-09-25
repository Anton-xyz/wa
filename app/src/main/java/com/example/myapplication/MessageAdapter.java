package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {
    private final List<Message> messageList;
    private final boolean isMainActivity;

    public MessageAdapter(List<Message> messageList, boolean isMainActivity) {
        this.messageList = messageList;
        this.isMainActivity = isMainActivity;
    }

    public static class MessageViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessageLeft, tvMessageRight;

        public MessageViewHolder(View itemView) {
            super(itemView);
            tvMessageLeft = itemView.findViewById(R.id.tvMessageLeft);
            tvMessageRight = itemView.findViewById(R.id.tvMessageRight);
        }
    }

    @Override
    public MessageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_message, parent, false);
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MessageViewHolder holder, int position) {
        Message message = messageList.get(position);

        if (isMainActivity) {
            if (message.isSender()) {
                holder.tvMessageRight.setText(message.getText());
                holder.tvMessageRight.setVisibility(View.VISIBLE);
                holder.tvMessageLeft.setVisibility(View.GONE);
            } else {
                holder.tvMessageLeft.setText(message.getText());
                holder.tvMessageLeft.setVisibility(View.VISIBLE);
                holder.tvMessageRight.setVisibility(View.GONE);
            }
        } else {
            if (message.isSender()) {
                holder.tvMessageLeft.setText(message.getText());
                holder.tvMessageLeft.setVisibility(View.VISIBLE);
                holder.tvMessageRight.setVisibility(View.GONE);
            } else {
                holder.tvMessageRight.setText(message.getText());
                holder.tvMessageRight.setVisibility(View.VISIBLE);
                holder.tvMessageLeft.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }
}
