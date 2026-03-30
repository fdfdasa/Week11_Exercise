package com.example.newweek11.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newweek11.R;
import com.example.newweek11.model.Match;

import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {
    private List<Match> matches;
    public MatchAdapter(List<Match> matches) {
        this.matches = matches;
    }


    @NonNull
    @Override
    public MatchAdapter.MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchAdapter.MatchViewHolder holder, int position) {
        Match match = matches.get(position);
        holder.textMatchName.setText(match.getName());
        holder.textScore.setText("Score: " + match.getScore());
        holder.textMatchLeague.setText("League: " + match.getLeague());
        holder.textDate.setText("Date: " + match.getDate());
        holder.textMatchStadium.setText("Stadium: " + match.getStadium());
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    public static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView textMatchName, textScore, textMatchLeague, textDate, textMatchStadium;

        public MatchViewHolder(View itemView) {
            super(itemView);
            textMatchName = itemView.findViewById(R.id.textMatchName);
            textScore = itemView.findViewById(R.id.textScore);
            textMatchLeague = itemView.findViewById(R.id.textMatchLeague);
            textDate = itemView.findViewById(R.id.textDate);
            textMatchStadium = itemView.findViewById(R.id.textMatchStadium);
        }
    }
}
