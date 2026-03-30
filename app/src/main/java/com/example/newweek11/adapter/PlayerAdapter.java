package com.example.newweek11.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newweek11.R;
import com.example.newweek11.model.Player;

import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder>{
    private List<Player> players;

    public PlayerAdapter(List<Player> players) {
        this.players = players;
    }

    @NonNull
    @Override
    public PlayerAdapter.PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerAdapter.PlayerViewHolder holder, int position) {
        Player player = players.get(position);
        holder.textPlayerName.setText(player.getName());
        holder.textPosition.setText("Position: " + player.getPosition());
        holder.textTeam.setText("Team: " + player.getTeam());
        holder.textNationality.setText("Nationality: " + player.getNationality());
        holder.textJerseyNumber.setText("Jersey Number: " + player.getJerseyNumber());
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    public static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView textPlayerName, textPosition, textTeam, textNationality, textJerseyNumber;

        public PlayerViewHolder(View itemView) {
            super(itemView);
            textPlayerName = itemView.findViewById(R.id.textPlayerName);
            textPosition = itemView.findViewById(R.id.textPosition);
            textTeam = itemView.findViewById(R.id.textTeam);
            textNationality = itemView.findViewById(R.id.textNationality);
            textJerseyNumber = itemView.findViewById(R.id.textJerseyNumber);
        }
    }
}
