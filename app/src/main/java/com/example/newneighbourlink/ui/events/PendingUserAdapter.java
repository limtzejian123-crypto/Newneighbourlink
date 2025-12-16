package com.example.newneighbourlink.ui.events;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;

import java.util.List;

public class PendingUserAdapter
        extends RecyclerView.Adapter<PendingUserAdapter.UserViewHolder> {

    // ✅ CALLBACK INTERFACE
    public interface OnApproveClickListener {
        void onApprove(String userId);
    }

    private final List<String> pendingUsers;
    private final OnApproveClickListener listener;

    // ✅ CORRECT CONSTRUCTOR
    public PendingUserAdapter(
            List<String> pendingUsers,
            OnApproveClickListener listener) {

        this.pendingUsers = pendingUsers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_pending_user, parent, false);
        return new UserViewHolder(v);
    }

    @Override
    public void onBindViewHolder(
            @NonNull UserViewHolder holder,
            int position) {

        String userId = pendingUsers.get(position);

        holder.txtUserId.setText(userId);

        holder.btnApprove.setOnClickListener(v ->
                listener.onApprove(userId)
        );
    }

    @Override
    public int getItemCount() {
        return pendingUsers.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {

        TextView txtUserId;
        Button btnApprove;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUserId = itemView.findViewById(R.id.txtUserId);
            btnApprove = itemView.findViewById(R.id.btnApprove);
        }
    }
}
