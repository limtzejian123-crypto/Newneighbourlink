package com.example.newneighbourlink.ui.chat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;


import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private EditText edt;
    private Button btnSend;

    private String requestId;
    private String currentUserId;

    private FirebaseFirestore db;
    private List<ChatMessage> messages = new ArrayList<>();
    private ChatMessageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        requestId = getIntent().getStringExtra("requestId");
        if (requestId == null) {
            Toast.makeText(this, "Chat error: missing request", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        currentUserId = FirebaseAuth.getInstance().getUid();
        db = FirebaseFirestore.getInstance();

        recycler = findViewById(R.id.recyclerChat);
        edt = findViewById(R.id.edtMessage);
        btnSend = findViewById(R.id.btnSend);

        adapter = new ChatMessageAdapter(messages);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        listenForMessages();

        btnSend.setOnClickListener(v -> sendMessage());
    }

    private void sendMessage() {
        String text = edt.getText().toString().trim();
        if (text.isEmpty()) return;

        ChatMessage msg = new ChatMessage(text, currentUserId, System.currentTimeMillis());

        db.collection("requests")
                .document(requestId)
                .collection("messages")
                .add(msg);

        edt.setText("");
    }

    private void listenForMessages() {
        db.collection("requests")
                .document(requestId)
                .collection("messages")
                .orderBy("timestamp")
                .addSnapshotListener((snap, e) -> {
                    if (snap == null) return;
                    messages.clear();
                    for (DocumentSnapshot d : snap) {
                        messages.add(d.toObject(ChatMessage.class));
                    }
                    adapter.notifyDataSetChanged();
                    recycler.scrollToPosition(messages.size() - 1);
                });
    }
}
