package com.example.newweek11.repository;

import com.example.newweek11.model.Player;

import java.util.List;

public class PlayerRepository extends Repository<Player>{
    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equals(team));
    }
}
