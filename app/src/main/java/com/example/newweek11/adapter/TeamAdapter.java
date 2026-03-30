package com.example.newweek11.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newweek11.R;
import com.example.newweek11.model.Team;

import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder>{
    private List<Team> teams;

    public TeamAdapter(List<Team> teams) {
        this.teams = teams;
    }

    @NonNull
    @Override
    public TeamAdapter.TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamAdapter.TeamViewHolder holder, int position) {
        Team team = teams.get(position);
        holder.textTeamName.setText(team.getName());
        holder.textCountry.setText("Country: " + team.getCountry());
        holder.textLeague.setText("League: " + team.getLeague());
        holder.textStadium.setText("Stadium: " + team.getStadium());
        holder.textFoundedYear.setText("Founded: " + team.getFoundedYear());
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    public static class TeamViewHolder extends RecyclerView.ViewHolder {
        TextView textTeamName, textCountry, textLeague, textStadium, textFoundedYear;

        public TeamViewHolder(View itemView) {
            super(itemView);
            textTeamName    = itemView.findViewById(R.id.textTeamName);
            textCountry     = itemView.findViewById(R.id.textCountry);
            textLeague      = itemView.findViewById(R.id.textLeague);
            textStadium     = itemView.findViewById(R.id.textStadium);
            textFoundedYear = itemView.findViewById(R.id.textFoundedYear);
        }
    }
}


