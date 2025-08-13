package view;

import model.Player;
import java.util.List;

public class PlayerView {
    public void displayPlayer(Player player) {
        System.out.println("ID: " + player.getId() +
                           ", Name: " + player.getName() +
                           ", Team: " + player.getTeam() +
                           ", Role: " + player.getRole() +
                           ", Runs: " + player.getRuns() +
                           ", Wickets: " + player.getWickets());
    }

    public void displayTeamRoster(List<Player> teamPlayers) {
        for (Player p : teamPlayers) {
            displayPlayer(p);
        }
    }

    public void displayTopPlayer(String title, Player player) {
        System.out.println(title + ": " + player.getName() +
                           " (" + player.getTeam() + ")");
    }
}
