package com.example.newneighbourlink.ui.events;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class EventsAdapter extends RecyclerView.Adapter<EventsAdapter.EventViewHolder> {

    private final List<EventModel> eventList;
    private final String currentUserId;
    private final FragmentActivity activity; // ✅ SAFE reference

    // ✅ CONSTRUCTOR
    public EventsAdapter(FragmentActivity activity, List<EventModel> eventList) {
        this.activity = activity;
        this.eventList = eventList;
        this.currentUserId = FirebaseAuth.getInstance().getUid();
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(v);
    }

    @Override
    public void onBindViewHolder(
            @NonNull EventViewHolder holder,
            int position) {

        EventModel event = eventList.get(position);

        holder.txtEventTitle.setText(event.getTitle());
        holder.txtEventLocation.setText(event.getLocation());

        int joinedCount =
                event.getJoinedUsers() == null
                        ? 0
                        : event.getJoinedUsers().size();

        holder.txtJoinedCount.setText("Joined: " + joinedCount);

        boolean isOwner =
                currentUserId != null &&
                        event.getOwnerId() != null &&
                        event.getOwnerId().equals(currentUserId);

        if (isOwner) {
            holder.btnManageEvent.setVisibility(View.VISIBLE);
            holder.btnJoinEvent.setVisibility(View.GONE);
        } else {
            holder.btnManageEvent.setVisibility(View.GONE);
            holder.btnJoinEvent.setVisibility(View.VISIBLE);
        }

        // 👑 OWNER → MANAGE
        holder.btnManageEvent.setOnClickListener(v -> {
            if (event.getId() == null) {
                Toast.makeText(activity,
                        "Event ID missing",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Bundle bundle = new Bundle();
            bundle.putString("eventId", event.getId());

            EventManageFragment fragment = new EventManageFragment();
            fragment.setArguments(bundle);

            activity.getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit();
        });

        // 🙋 USER → JOIN (pending)
        holder.btnJoinEvent.setOnClickListener(v -> {
            if (event.getId() == null || currentUserId == null) return;

            FirebaseFirestore.getInstance()
                    .collection("events")
                    .document(event.getId())
                    .update("pendingUsers." + currentUserId, true)
                    .addOnSuccessListener(aVoid ->
                            Toast.makeText(v.getContext(),
                                    "Join request sent",
                                    Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(v.getContext(),
                                    "Failed to send request",
                                    Toast.LENGTH_SHORT).show());
        });
    }

    // ✅ MUST BE OUTSIDE onBindViewHolder
    @Override
    public int getItemCount() {
        return eventList.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {

        TextView txtEventTitle, txtEventLocation, txtJoinedCount;
        Button btnJoinEvent, btnManageEvent;

        EventViewHolder(@NonNull View itemView) {
            super(itemView);

            txtEventTitle = itemView.findViewById(R.id.txtEventTitle);
            txtEventLocation = itemView.findViewById(R.id.txtEventLocation);
            txtJoinedCount = itemView.findViewById(R.id.txtJoinedCount);
            btnJoinEvent = itemView.findViewById(R.id.btnJoinEvent);
            btnManageEvent = itemView.findViewById(R.id.btnManageEvent);
        }
    }
}
