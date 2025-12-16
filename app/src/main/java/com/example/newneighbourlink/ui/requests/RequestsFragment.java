package com.example.newneighbourlink.ui.requests;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.android.material.chip.Chip;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RequestsFragment extends Fragment {

    private RecyclerView recyclerView;
    private RequestAdapter adapter;
    private final List<RequestModel> list = new ArrayList<>();

    private FirebaseFirestore db;
    private String userId;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_requests, container, false);

        // Firebase
        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getUid();

        // RecyclerView
        recyclerView = view.findViewById(R.id.recyclerRequests);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new RequestAdapter(requireContext(), list);

        recyclerView.setAdapter(adapter);

        // ➕ Post Button (MATCHES XML)
        ImageButton btnPost = view.findViewById(R.id.btnPost);
        btnPost.setOnClickListener(v -> showCreateRequestDialog());

        // Chips
        Chip chipAll = view.findViewById(R.id.chipAll);
        Chip chipOpen = view.findViewById(R.id.chipOpen);
        Chip chipCompleted = view.findViewById(R.id.chipCompleted);

        chipAll.setOnClickListener(v -> loadRequests(null));
        chipOpen.setOnClickListener(v -> loadRequests("OPEN"));
        chipCompleted.setOnClickListener(v -> loadRequests("COMPLETED"));

        // Initial load
        loadRequests(null);

        return view;
    }

    // 🔄 Load requests
    private void loadRequests(String status) {
        list.clear();

        if (status == null) {
            db.collection("requests")
                    .get()
                    .addOnSuccessListener(qs -> {
                        for (var doc : qs) {
                            RequestModel r = doc.toObject(RequestModel.class);
                            r.setId(doc.getId());
                            list.add(r);
                        }
                        adapter.notifyDataSetChanged();
                    });
        } else {
            db.collection("requests")
                    .whereEqualTo("status", status)
                    .get()
                    .addOnSuccessListener(qs -> {
                        for (var doc : qs) {
                            RequestModel r = doc.toObject(RequestModel.class);
                            r.setId(doc.getId());
                            list.add(r);
                        }
                        adapter.notifyDataSetChanged();
                    });
        }
    }

    // 🧾 Create Request Dialog
    private void showCreateRequestDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = LayoutInflater.from(getContext())
                .inflate(R.layout.dialog_create_request, null);

        EditText edtTitle = dialogView.findViewById(R.id.edtTitle);
        EditText edtDescription = dialogView.findViewById(R.id.edtDescription);
        Spinner spnCategory = dialogView.findViewById(R.id.spnCategory);

        // Spinner data
        String[] categories = {"Community", "Errand", "Repair", "Other"};
        spnCategory.setAdapter(new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_dropdown_item,
                categories
        ));

        builder.setView(dialogView)
                .setTitle("Create Help Request")
                .setPositiveButton("Post", (d, which) -> {
                    String title = edtTitle.getText().toString().trim();
                    String desc = edtDescription.getText().toString().trim();
                    String category = spnCategory.getSelectedItem().toString();

                    if (!title.isEmpty()) {
                        createRequest(title, desc, category);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    // 📤 Save request to Firestore
    private void createRequest(String title, String desc, String category) {
        if (userId == null) return;

        Map<String, Object> data = new HashMap<>();
        data.put("title", title);
        data.put("description", desc);
        data.put("category", category);
        data.put("status", "OPEN");
        data.put("ownerId", userId);
        data.put("acceptedBy", null);

        db.collection("requests")
                .add(data)
                .addOnSuccessListener(doc -> loadRequests(null));
    }
}
