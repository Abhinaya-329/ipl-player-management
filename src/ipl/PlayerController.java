package ipl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n1. Add Player\n2. View All Players\n3. Exit");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    addPlayer();
                    break;
                case 2:
                    view.displayAllPlayers(players);
                    break;
                case 3:
                    view.showMessage("Exiting...");
                    return;
                default:
                    view.showMessage("Invalid choice!");
            }
        }
    }

    private void addPlayer() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Team: ");
        String team = sc.nextLine();
        System.out.print("Enter Role: ");
        String role = sc.nextLine();
        System.out.print("Enter Runs: ");
        int runs = sc.nextInt();
        System.out.print("Enter Wickets: ");
        int wickets = sc.nextInt();
        Player p = new Player(id, name, team, role, runs, wickets);
        players.add(p);
        view.showMessage("Player added successfully.");
    }
}
