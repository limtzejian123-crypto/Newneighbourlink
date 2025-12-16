package com.example.newneighbourlink.ui.rewards;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newneighbourlink.R;
import com.example.newneighbourlink.ui.users.UserModel;

import java.util.List;

public class ScoreboardAdapter
        extends RecyclerView.Adapter<ScoreboardAdapter.ViewHolder> {

    private final List<UserModel> users;

    public ScoreboardAdapter(List<UserModel> users) {
        this.users = users;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_scoreboard, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        UserModel user = users.get(position);

        holder.txtRank.setText(String.valueOf(position + 1));
        holder.txtName.setText(user.name);
        holder.txtScore.setText(String.valueOf(user.communityScore));
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtRank, txtName, txtScore;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtRank = itemView.findViewById(R.id.txtRank);
            txtName = itemView.findViewById(R.id.txtName);
            txtScore = itemView.findViewById(R.id.txtScore);
        }
    }
}
