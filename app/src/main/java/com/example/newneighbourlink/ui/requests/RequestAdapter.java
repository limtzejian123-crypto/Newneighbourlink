package com.example.newneighbourlink.ui.requests;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class RequestAdapter
        extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    private final List<RequestModel> requestList;
    private final String currentUserId;

    // ✅ MAIN CONSTRUCTOR
    public RequestAdapter(List<RequestModel> requestList) {
        this.requestList = requestList;
        this.currentUserId = FirebaseAuth.getInstance().getUid();
    }

    // ✅ COMPATIBILITY CONSTRUCTOR (FIXES YOUR ERROR)
    public RequestAdapter(android.content.Context context,
                          List<RequestModel> requestList) {
        this(requestList);
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_request, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RequestViewHolder holder,
            int position) {

        RequestModel request = requestList.get(position);

        holder.txtTitle.setText(request.getTitle());
        holder.txtDesc.setText(request.getDescription());
        holder.txtStatus.setText(request.getStatus());
        holder.txtMeta.setText("Posted nearby");

        boolean isOwner =
                currentUserId != null &&
                        request.getOwnerId() != null &&
                        request.getOwnerId().equals(currentUserId);

        // ❌ Owner cannot accept own request
        if (isOwner || !"OPEN".equals(request.getStatus())) {
            holder.btnAccept.setVisibility(View.GONE);
        } else {
            holder.btnAccept.setVisibility(View.VISIBLE);
        }

        holder.btnAccept.setOnClickListener(v -> {

            if (isOwner) {
                Toast.makeText(v.getContext(),
                        "You cannot accept your own request",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            FirebaseFirestore.getInstance()
                    .collection("requests")
                    .document(request.getId())
                    .update(
                            "status", "ACCEPTED",
                            "acceptedBy", currentUserId
                    )
                    .addOnSuccessListener(aVoid ->
                            Toast.makeText(v.getContext(),
                                    "Request accepted",
                                    Toast.LENGTH_SHORT).show()
                    )
                    .addOnFailureListener(e ->
                            Toast.makeText(v.getContext(),
                                    "Failed to accept request",
                                    Toast.LENGTH_SHORT).show()
                    );
        });
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDesc, txtMeta, txtStatus;
        Button btnAccept;

        RequestViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDesc = itemView.findViewById(R.id.txtDesc);
            txtMeta = itemView.findViewById(R.id.txtMeta);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            btnAccept = itemView.findViewById(R.id.btnAccept);
        }
    }
}
