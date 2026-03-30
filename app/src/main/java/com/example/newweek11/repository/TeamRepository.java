package com.example.newweek11.repository;

import com.example.newweek11.model.Team;

import java.util.List;

public class TeamRepository extends Repository<Team>{
    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equals(league));
    }
}
