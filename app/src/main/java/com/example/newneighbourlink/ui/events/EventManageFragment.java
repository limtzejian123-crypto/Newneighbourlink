package com.example.newneighbourlink.ui.events;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FieldValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EventManageFragment extends Fragment {

    private String eventId;
    private final List<String> pendingUsers = new ArrayList<>();
    private PendingUserAdapter adapter;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_event_manage, container, false);

        // ✅ SAFETY CHECK
        if (getArguments() == null || !getArguments().containsKey("eventId")) {
            Toast.makeText(getContext(), "Invalid event", Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
            return view;
        }

        eventId = getArguments().getString("eventId");

        RecyclerView recycler = view.findViewById(R.id.recyclerPendingUsers);
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PendingUserAdapter(pendingUsers, this::approveUser);
        recycler.setAdapter(adapter);

        loadPendingUsers(); // 🔥 THIS IS THE KEY

        return view;
    }

    private void loadPendingUsers() {
        FirebaseFirestore.getInstance()
                .collection("events")
                .document(eventId)
                .addSnapshotListener((snapshot, error) -> {

                    pendingUsers.clear();

                    if (snapshot == null || !snapshot.exists()) return;

                    // 🔥 VERY IMPORTANT PART
                    Map<String, Object> map =
                            (Map<String, Object>) snapshot.get("pendingUsers");

                    if (map != null) {
                        pendingUsers.addAll(map.keySet());
                    }

                    adapter.notifyDataSetChanged();
                });
    }

    private void approveUser(String userId) {
        FirebaseFirestore.getInstance()
                .collection("events")
                .document(eventId)
                .update(
                        "pendingUsers." + userId, FieldValue.delete(),
                        "joinedUsers." + userId, true
                )
                .addOnSuccessListener(aVoid ->
                        Toast.makeText(getContext(),
                                "User approved",
                                Toast.LENGTH_SHORT).show()
                );
    }
}
