package com.example.newneighbourlink.ui.volunteer;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.example.newneighbourlink.ui.chat.ChatActivity;
import com.example.newneighbourlink.ui.requests.RequestModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class VolunteerTaskAdapter
        extends RecyclerView.Adapter<VolunteerTaskAdapter.ViewHolder> {

    private final List<RequestModel> list;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final String userId = FirebaseAuth.getInstance().getUid();

    public VolunteerTaskAdapter(List<RequestModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_volunteer_task, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        RequestModel r = list.get(pos);

        h.txtTitle.setText(r.getTitle());
        h.txtStatus.setText(r.getStatus());

        // Disable button if already completed
        if ("COMPLETED".equals(r.getStatus())) {
            h.btnComplete.setEnabled(false);
            h.btnComplete.setText("Completed");
        } else {
            h.btnComplete.setEnabled(true);
            h.btnComplete.setText("Complete");
        }

        // CHAT
        h.btnChat.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), ChatActivity.class);
            i.putExtra("requestId", r.getId());
            i.putExtra("otherUserId", r.getOwnerId());
            v.getContext().startActivity(i);
        });

        // COMPLETE TASK
        h.btnComplete.setOnClickListener(v -> completeTask(r, h));
    }

    private void completeTask(RequestModel r, ViewHolder h) {
        if (r.getId() == null) return;

        FirebaseFirestore db = FirebaseFirestore.getInstance();
        String currentUserId = FirebaseAuth.getInstance().getUid();
        if (currentUserId == null) return;

        // 1️⃣ Mark task completed
        db.collection("requests")
                .document(r.getId())
                .update("status", "COMPLETED")
                .addOnSuccessListener(unused -> {

                    // 2️⃣ Ensure user doc exists
                    db.collection("users")
                            .document(currentUserId)
                            .set(
                                    new java.util.HashMap<String, Object>() {{
                                        put("communityScore", 0);
                                    }},
                                    com.google.firebase.firestore.SetOptions.merge()
                            );

                    // 3️⃣ Increment score
                    db.collection("users")
                            .document(currentUserId)
                            .update(
                                    "communityScore",
                                    com.google.firebase.firestore.FieldValue.increment(1)
                            );

                    // 🔥 4️⃣ SAVE REWARD HISTORY (THIS WAS MISSING)
                    java.util.Map<String, Object> reward = new java.util.HashMap<>();
                    reward.put("title", r.getTitle());   // project / task name
                    reward.put("score", 1);
                    reward.put("time", System.currentTimeMillis());

                    db.collection("users")
                            .document(currentUserId)
                            .collection("rewardHistory")
                            .add(reward);

                    // 5️⃣ Update UI
                    r.setStatus("COMPLETED");
                    h.txtStatus.setText("COMPLETED");
                    h.btnComplete.setEnabled(false);
                    h.btnComplete.setText("Completed");
                });
    }





    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtStatus;
        Button btnChat, btnComplete;

        ViewHolder(View v) {
            super(v);
            txtTitle = v.findViewById(R.id.txtTitle);
            txtStatus = v.findViewById(R.id.txtStatus);
            btnChat = v.findViewById(R.id.btnChat);
            btnComplete = v.findViewById(R.id.btnComplete);
        }
    }
}
