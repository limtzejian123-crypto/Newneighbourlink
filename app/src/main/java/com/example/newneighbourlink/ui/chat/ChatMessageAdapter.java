package com.example.newneighbourlink.ui.chat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.auth.FirebaseAuth;

import java.util.List;

public class ChatMessageAdapter
        extends RecyclerView.Adapter<ChatMessageAdapter.VH> {

    private final List<ChatMessage> messages;
    private final String currentUserId;

    public ChatMessageAdapter(List<ChatMessage> messages) {
        this.messages = messages;
        this.currentUserId = FirebaseAuth.getInstance().getUid();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_chat_message, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        ChatMessage msg = messages.get(position);
        h.txtMessage.setText(msg.getText());

        boolean isMine = msg.getSenderId().equals(currentUserId);

        // Background bubble
        h.txtMessage.setBackgroundResource(
                isMine ? R.drawable.bg_chat_sent
                        : R.drawable.bg_chat_received
        );

        // ✅ FIX: cast to LinearLayout (NOT ViewGroup)
        LinearLayout container = (LinearLayout) h.itemView;
        container.setGravity(isMine
                ? android.view.Gravity.END
                : android.view.Gravity.START);
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtMessage;

        VH(View v) {
            super(v);
            txtMessage = v.findViewById(R.id.txtMessage);
        }
    }
}
