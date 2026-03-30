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
import com.example.newweek11.adapter.PlayerAdapter;
import com.example.newweek11.model.Player;
import com.example.newweek11.repository.PlayerRepository;
import com.example.newweek11.util.DataProvider;

public class PlayersFragment extends Fragment {
    private PlayerRepository playerRepository;
    private PlayerAdapter playerAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_players, container, false);

    // 1. Setup repository and load data
    playerRepository = new PlayerRepository();

    DataProvider dataProvider = new DataProvider();
    for (Player player : dataProvider.createSamplePlayers()) {
        playerRepository.addItem(player);
    }


    // 2. Setup RecyclerView
    RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    playerAdapter = new PlayerAdapter(playerRepository.getAll());
    recyclerView.setAdapter(playerAdapter);

    // 3. Setup filter button
    EditText editTextFilter = view.findViewById(R.id.editTextFilter);
    Button buttonFilter = view.findViewById(R.id.buttonFilter);
    buttonFilter.setOnClickListener(v -> {
        String query = editTextFilter.getText().toString();
        playerAdapter = new PlayerAdapter(playerRepository.filterByTeam(query));
        recyclerView.setAdapter(playerAdapter);
    });
    return view;
    }
}
