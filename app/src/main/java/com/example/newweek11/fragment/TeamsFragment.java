package com.example.newweek11.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.newweek11.R;
import com.example.newweek11.adapter.TeamAdapter;
import com.example.newweek11.iterator.TeamIterator;
import com.example.newweek11.model.Team;
import com.example.newweek11.repository.TeamRepository;
import com.example.newweek11.util.DataProvider;

public class TeamsFragment extends Fragment {

    private TeamRepository teamRepository;
    private TeamAdapter teamAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_teams, container, false);

        // 1. Setup repository and load data
        teamRepository = new TeamRepository();

        DataProvider dataProvider = new DataProvider();
        TeamIterator iterator = new TeamIterator(dataProvider.createSampleTeams());
        while (iterator.hasNext()) {
            teamRepository.addItem(iterator.next());
        }


        // 2. Setup RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        teamAdapter = new TeamAdapter(teamRepository.getAll());
        recyclerView.setAdapter(teamAdapter);

        // 3. Setup filter button
        EditText editTextFilter = view.findViewById(R.id.editTextFilter);
        Button buttonFilter = view.findViewById(R.id.buttonFilter);
        buttonFilter.setOnClickListener(v -> {
            String query = editTextFilter.getText().toString();
            teamAdapter = new TeamAdapter(teamRepository.filterByLeague(query));
            recyclerView.setAdapter(teamAdapter);
        });
        return view;
    }
}
