package com.example.newneighbourlink.ui.rewards;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

public class RewardManager {

    private static final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public static void incrementCompletedTask(String userId) {
        DocumentReference ref = db.collection("users").document(userId);

        db.runTransaction(transaction -> {
            Long current = transaction.get(ref).getLong("completedTasks");
            long updated = (current == null ? 0 : current) + 1;

            transaction.set(ref,
                    new RewardData(updated),
                    SetOptions.merge());

            return null;
        });
    }

    static class RewardData {
        public long completedTasks;
        public String badge;

        RewardData(long count) {
            completedTasks = count;
            if (count >= 10) badge = "GOLD";
            else if (count >= 5) badge = "SILVER";
            else badge = "BRONZE";
        }
    }
}
