package com.example.newneighbourlink.ui.rewards;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RewardFragment extends Fragment {

    private TextView txtCount, txtBadge;
    private RecyclerView recyclerRewards;

    private RewardHistoryAdapter adapter;
    private final List<Map<String, Object>> history = new ArrayList<>();

    private FirebaseFirestore db;
    private String userId;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_rewards, container, false);

        txtCount = view.findViewById(R.id.txtCount);
        txtBadge = view.findViewById(R.id.txtBadge);
        recyclerRewards = view.findViewById(R.id.recyclerRewards);

        recyclerRewards.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new RewardHistoryAdapter(history);
        recyclerRewards.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getUid();

        listenToRewards();
        loadRewardHistory();

        return view;
    }

    // 🔄 SCORE + BADGE
    private void listenToRewards() {
        if (userId == null) return;

        db.collection("users")
                .document(userId)
                .addSnapshotListener((snapshot, e) -> {
                    if (snapshot != null && snapshot.exists()) {

                        long score = snapshot.getLong("communityScore") != null
                                ? snapshot.getLong("communityScore")
                                : 0;

                        txtCount.setText(String.valueOf(score));
                        txtBadge.setText(getBadge(score));
                    }
                });
    }

    // 📜 TASK → SCORE HISTORY
    private void loadRewardHistory() {
        if (userId == null) return;

        db.collection("users")
                .document(userId)
                .collection("rewardHistory")
                .addSnapshotListener((snapshots, e) -> {

                    history.clear();

                    if (snapshots != null) {
                        for (var d : snapshots) {
                            history.add(d.getData());
                        }
                    }

                    // ✅ COMPLETED TASK COUNT = NUMBER OF HISTORY ITEMS
                    int completedTasks = history.size();
                    txtCount.setText(String.valueOf(completedTasks));
                    txtBadge.setText(getBadge(completedTasks));

                    adapter.notifyDataSetChanged();
                });
    }


    private String getBadge(long score) {
        if (score >= 10) return "Gold 🥇";
        if (score >= 5) return "Silver 🥈";
        return "Bronze 🥉";
    }
}
