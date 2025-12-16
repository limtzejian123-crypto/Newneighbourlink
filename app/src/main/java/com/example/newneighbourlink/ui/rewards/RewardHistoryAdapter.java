package com.example.newneighbourlink.ui.rewards;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;

import java.util.List;
import java.util.Map;

public class RewardHistoryAdapter
        extends RecyclerView.Adapter<RewardHistoryAdapter.ViewHolder> {

    private final List<Map<String, Object>> list;

    public RewardHistoryAdapter(List<Map<String, Object>> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reward, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Map<String, Object> item = list.get(pos);

        h.txtTitle.setText((String) item.get("title"));
        h.txtScore.setText("+" + item.get("score"));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtScore;

        ViewHolder(View v) {
            super(v);
            txtTitle = v.findViewById(R.id.txtTitle);
            txtScore = v.findViewById(R.id.txtScore);
        }
    }
}
