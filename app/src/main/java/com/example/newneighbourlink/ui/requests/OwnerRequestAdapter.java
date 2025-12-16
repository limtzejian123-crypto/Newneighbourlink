package com.example.newneighbourlink.ui.requests;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.example.newneighbourlink.ui.chat.ChatActivity;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class OwnerRequestAdapter
        extends RecyclerView.Adapter<OwnerRequestAdapter.VH> {

    private final List<RequestModel> list;

    public OwnerRequestAdapter(List<RequestModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_owner_request, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        RequestModel r = list.get(pos);

        h.txtTitle.setText(r.getTitle());
        h.txtStatus.setText(r.getStatus());

        // SHOW JOIN TASK BUTTON
        if ("ACCEPTED".equals(r.getStatus()) && !r.isOwnerJoined()) {

            h.btnJoin.setVisibility(View.VISIBLE);

            h.btnJoin.setOnClickListener(v -> {
                // Mark owner joined
                FirebaseFirestore.getInstance()
                        .collection("requests")
                        .document(r.getId())
                        .update("ownerJoined", true);

                // Open SAME chat room
                Intent i = new Intent(v.getContext(), ChatActivity.class);
                i.putExtra("requestId", r.getId());
                i.putExtra("otherUserId", r.getAcceptedBy());
                v.getContext().startActivity(i);
            });

        } else {
            h.btnJoin.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtTitle, txtStatus;
        Button btnJoin;

        VH(View v) {
            super(v);
            txtTitle = v.findViewById(R.id.txtTitle);
            txtStatus = v.findViewById(R.id.txtStatus);
            btnJoin = v.findViewById(R.id.btnJoin);
        }
    }
}
