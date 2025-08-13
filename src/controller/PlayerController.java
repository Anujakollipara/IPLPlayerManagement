package controller;

import model.Player;
import view.PlayerView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.view = view;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updateStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(runs);
                p.setWickets(wickets);
                break;
            }
        }
    }

    public void displayTeam(String team) {
        List<Player> teamPlayers = players.stream()
                .filter(p -> p.getTeam().equalsIgnoreCase(team))
                .collect(Collectors.toList());
        view.displayTeamRoster(teamPlayers);
    }

    public void displayPlayerById(int id) {
        players.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(view::displayPlayer);
    }

    public void displayTopScorer() {
        players.stream()
                .max(Comparator.comparingInt(Player::getRuns))
                .ifPresent(p -> view.displayTopPlayer("Top Scorer", p));
    }

    public void displayTopWicketTaker() {
        players.stream()
                .max(Comparator.comparingInt(Player::getWickets))
                .ifPresent(p -> view.displayTopPlayer("Top Wicket Taker", p));
    }
}
