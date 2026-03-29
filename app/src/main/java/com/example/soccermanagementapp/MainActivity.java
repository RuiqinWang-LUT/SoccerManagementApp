package com.example.soccermanagementapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.soccermanagementapp.data.MatchDataProvider;
import com.example.soccermanagementapp.data.PlayerDataProvider;
import com.example.soccermanagementapp.data.TeamDataProvider;
import com.example.soccermanagementapp.iterator.TeamIterator;
import com.example.soccermanagementapp.model.Match;
import com.example.soccermanagementapp.model.Player;
import com.example.soccermanagementapp.model.Team;
import com.example.soccermanagementapp.repository.Repository;

import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView textTeams;
    private TextView textPlayers;
    private TextView textMatches;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textTeams = findViewById(R.id.textTeams);
        textPlayers = findViewById(R.id.textPlayers);
        textMatches = findViewById(R.id.textMatches);

        Repository<Team> teamRepository = new Repository<>();
        Repository<Player> playerRepository = new Repository<>();
        Repository<Match> matchRepository = new Repository<>();

        List<Team> teams = new TeamDataProvider().getData();
        List<Player> players = new PlayerDataProvider().getData();
        List<Match> matches = new MatchDataProvider().getData();

        for (Team team : teams) {
            teamRepository.addItem(team);
        }

        for (Player player : players) {
            playerRepository.addItem(player);
        }

        for (Match match : matches) {
            matchRepository.addItem(match);
        }

        List<Team> filteredTeams = teamRepository.filterItems(
                team -> team.getCountry().equals("Spain") || team.getCountry().equals("England")
        );

        Collections.sort(players, (p1, p2) -> p1.getName().compareTo(p2.getName()));

        StringBuilder teamText = new StringBuilder("Teams:\n");
        TeamIterator iterator = new TeamIterator(filteredTeams);
        while (iterator.hasNext()) {
            Team team = iterator.next();
            teamText.append(team.getName())
                    .append(" - ")
                    .append(team.getLeague())
                    .append("\n");
        }

        StringBuilder playerText = new StringBuilder("Players:\n");
        for (Player player : players) {
            playerText.append(player.getName())
                    .append(" - ")
                    .append(player.getPosition())
                    .append("\n");
        }

        StringBuilder matchText = new StringBuilder("Matches:\n");
        for (Match match : matches) {
            matchText.append(match.getHomeTeam())
                    .append(" vs ")
                    .append(match.getAwayTeam())
                    .append(" : ")
                    .append(match.getScore())
                    .append("\n");
        }

        textTeams.setText(teamText.toString());
        textPlayers.setText(playerText.toString());
        textMatches.setText(matchText.toString());
    }
}