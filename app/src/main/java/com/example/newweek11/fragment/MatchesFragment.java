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
import com.example.newweek11.model.Match;
import com.example.newweek11.repository.MatchRepository;
import com.example.newweek11.adapter.MatchAdapter;
import com.example.newweek11.util.DataProvider;

public class MatchesFragment extends Fragment {
    private MatchRepository matchRepository;
    private MatchAdapter matchAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_matches, container, false);

        // 1. Setup repository and load data
        matchRepository = new MatchRepository();

        DataProvider dataProvider = new DataProvider();
        for (Match match : dataProvider.createSampleMatches()) {
            matchRepository.addItem(match);
        }
        // 2. Setup RecyclerView

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        matchAdapter = new MatchAdapter(matchRepository.getAll());
        recyclerView.setAdapter(matchAdapter);

        // 3. Setup filter button
        EditText editTextFilter = view.findViewById(R.id.editTextFilter);
        Button buttonFilter = view.findViewById(R.id.buttonFilter);
        buttonFilter.setOnClickListener(v -> {
            String query = editTextFilter.getText().toString();
            matchAdapter = new MatchAdapter(matchRepository.filterByTeam(query));
            recyclerView.setAdapter(matchAdapter);
        });
        return view;
    }
}
