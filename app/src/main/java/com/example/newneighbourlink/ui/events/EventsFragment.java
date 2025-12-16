package com.example.newneighbourlink.ui.events;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class EventsFragment extends Fragment {

    private final List<EventModel> list = new ArrayList<>();
    private EventsAdapter adapter;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_events, container, false);

        RecyclerView recycler = view.findViewById(R.id.recyclerEvents);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));

        // ✅ CORRECT ADAPTER USAGE
        adapter = new EventsAdapter(requireActivity(), list);
        recycler.setAdapter(adapter);

        // ➕ CREATE EVENT
        view.findViewById(R.id.btnCreateEvent).setOnClickListener(v ->
                requireActivity()
                        .getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, new CreateEventFragment())
                        .addToBackStack(null)
                        .commit()
        );

        loadEvents();
        return view;
    }

    private void loadEvents() {
        FirebaseFirestore.getInstance()
                .collection("events")
                .addSnapshotListener((snap, e) -> {
                    list.clear();
                    if (snap == null) return;

                    for (DocumentSnapshot d : snap.getDocuments()) {
                        EventModel m = d.toObject(EventModel.class);
                        if (m != null) {
                            m.setId(d.getId()); // ✅ REQUIRED
                            list.add(m);
                        }
                    }
                    adapter.notifyDataSetChanged();
                });
    }
}
