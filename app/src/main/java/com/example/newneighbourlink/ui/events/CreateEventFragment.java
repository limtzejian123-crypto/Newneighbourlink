package com.example.newneighbourlink.ui.events;

import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.newneighbourlink.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.*;

import java.util.*;

public class CreateEventFragment extends Fragment {

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_create_event, container, false);

        EditText edtTitle = v.findViewById(R.id.edtTitle);
        EditText edtLocation = v.findViewById(R.id.edtLocation);
        Button btnCreate = v.findViewById(R.id.btnCreateEvent);

        btnCreate.setOnClickListener(b ->
                createEvent(edtTitle.getText().toString(),
                        edtLocation.getText().toString()));

        return v;
    }

    private void createEvent(String title, String location) {
        String ownerId = FirebaseAuth.getInstance().getUid();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        DocumentReference ref = db.collection("events").document();

        Map<String, Object> event = new HashMap<>();
        event.put("title", title);
        event.put("location", location);
        event.put("ownerId", ownerId);
        event.put("joinedCount", 1);

        ref.set(event).addOnSuccessListener(u -> {
            Map<String, Object> owner = new HashMap<>();
            owner.put("userId", ownerId);
            owner.put("status", "APPROVED");

            ref.collection("participants")
                    .document(ownerId)
                    .set(owner);

            requireActivity().getSupportFragmentManager().popBackStack();
        });
    }
}
