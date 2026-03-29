package com.example.soccermanagementapp.data;

import com.example.soccermanagementapp.model.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerDataProvider implements DataProvider<Player> {
    @Override
    public List<Player> getData() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("Lionel Messi", 34, "Argentina", "Forward", "FC Barcelona", 10));
        players.add(new Player("Cristiano Ronaldo", 36, "Portugal", "Forward", "Juventus", 7));
        players.add(new Player("Robert Lewandowski", 32, "Poland", "Forward", "Bayern Munich", 9));
        players.add(new Player("Kevin De Bruyne", 29, "Belgium", "Midfielder", "Manchester City", 17));
        return players;
    }
}