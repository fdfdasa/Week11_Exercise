package com.example.newweek11.iterator;

import com.example.newweek11.model.Team;

import java.util.List;

public class TeamIterator implements CustomIterator<Team>{
    private List<Team> teams;
    private int index;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
        this.index = 0;
    }


    @Override
    public boolean hasNext() {
        return index < teams.size();
    }

    @Override
    public Team next() {
        if (hasNext()) {
            return teams.get(index++);
        } else {
            throw new IndexOutOfBoundsException("No more teams to iterate");
        }
    }
}
