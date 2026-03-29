package com.example.soccermanagementapp.data;

import com.example.soccermanagementapp.model.Team;

import java.util.ArrayList;
import java.util.List;

public class TeamDataProvider implements DataProvider<Team> {
    @Override
    public List<Team> getData() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("FC Barcelona", "Spain", "La Liga", "Camp Nou", 1899));
        teams.add(new Team("Manchester United", "England", "Premier League", "Old Trafford", 1878));
        teams.add(new Team("Bayern Munich", "Germany", "Bundesliga", "Allianz Arena", 1900));
        teams.add(new Team("Juventus", "Italy", "Serie A", "Allianz Stadium", 1897));
        return teams;
    }
}