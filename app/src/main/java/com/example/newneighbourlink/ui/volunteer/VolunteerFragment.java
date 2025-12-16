package com.example.newneighbourlink.ui.volunteer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.example.newneighbourlink.ui.requests.RequestModel;
import com.example.newneighbourlink.util.TaskStatus;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class VolunteerFragment extends Fragment {

    private RecyclerView recyclerView;
    private VolunteerTaskAdapter adapter;
    private TextView txtEmptyVolunteer, txtVolunteerSubtitle;
    private MaterialButton btnAccepted, btnCompleted;

    private final List<RequestModel> taskList = new ArrayList<>();
    private String currentUserId;
    private String currentStatus = TaskStatus.ACCEPTED;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_volunteer, container, false);

        currentUserId = FirebaseAuth.getInstance().getUid();

        recyclerView = view.findViewById(R.id.recyclerVolunteer);
        txtEmptyVolunteer = view.findViewById(R.id.txtEmptyVolunteer);
        txtVolunteerSubtitle = view.findViewById(R.id.txtVolunteerSubtitle);
        btnAccepted = view.findViewById(R.id.btnAccepted);
        btnCompleted = view.findViewById(R.id.btnCompleted);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        // IMPORTANT: attach adapter ONCE
        if (adapter == null) {
            adapter = new VolunteerTaskAdapter(taskList);
            recyclerView.setAdapter(adapter);
        }

        setAcceptedTabActive();
        txtVolunteerSubtitle.setText("Tasks you have accepted (within 5km)");
        loadTasksByStatus(TaskStatus.ACCEPTED);

        setupTabClicks();

        return view;
    }

    private void setupTabClicks() {
        btnAccepted.setOnClickListener(v -> {
            if (!currentStatus.equals(TaskStatus.ACCEPTED)) {
                currentStatus = TaskStatus.ACCEPTED;
                setAcceptedTabActive();
                txtVolunteerSubtitle.setText("Tasks you have accepted (within 5km)");
                loadTasksByStatus(TaskStatus.ACCEPTED);
            }
        });

        btnCompleted.setOnClickListener(v -> {
            if (!currentStatus.equals(TaskStatus.COMPLETED)) {
                currentStatus = TaskStatus.COMPLETED;
                setCompletedTabActive();
                txtVolunteerSubtitle.setText("Tasks you have completed");
                loadTasksByStatus(TaskStatus.COMPLETED);
            }
        });
    }

    private void loadTasksByStatus(String status) {
        if (currentUserId == null) return;

        FirebaseFirestore.getInstance()
                .collection("requests")
                .whereEqualTo("acceptedBy", currentUserId)
                .whereEqualTo("status", status)
                .get()
                .addOnSuccessListener(query -> {
                    taskList.clear();

                    for (DocumentSnapshot doc : query.getDocuments()) {
                        RequestModel model = doc.toObject(RequestModel.class);
                        if (model != null) {
                            model.setId(doc.getId());
                            taskList.add(model);
                        }
                    }

                    adapter.notifyDataSetChanged();
                    updateEmptyState();
                })
                .addOnFailureListener(e -> {
                    txtEmptyVolunteer.setText("Failed to load tasks");
                    txtEmptyVolunteer.setVisibility(View.VISIBLE);
                    recyclerView.setVisibility(View.GONE);
                });
    }

    private void updateEmptyState() {
        if (taskList.isEmpty()) {
            txtEmptyVolunteer.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            txtEmptyVolunteer.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }

    private void setAcceptedTabActive() {
        btnAccepted.setBackgroundTintList(
                ContextCompat.getColorStateList(requireContext(), R.color.purple_500));
        btnAccepted.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white));

        btnCompleted.setBackgroundTintList(
                ContextCompat.getColorStateList(requireContext(), R.color.purple_100));
        btnCompleted.setTextColor(ContextCompat.getColor(requireContext(), R.color.purple_500));
    }

    private void setCompletedTabActive() {
        btnCompleted.setBackgroundTintList(
                ContextCompat.getColorStateList(requireContext(), R.color.purple_500));
        btnCompleted.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white));

        btnAccepted.setBackgroundTintList(
                ContextCompat.getColorStateList(requireContext(), R.color.purple_100));
        btnAccepted.setTextColor(ContextCompat.getColor(requireContext(), R.color.purple_500));
    }
}
