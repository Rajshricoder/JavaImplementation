import java.util.ArrayList;
import java.util.Scanner;

public class SportsCoreTeam {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ArrayLists to store students participating in Football and Cricket
        ArrayList<String> footballPlayers = new ArrayList<>();
        ArrayList<String> cricketPlayers = new ArrayList<>();
        
        // Taking input for football players
        System.out.print("Enter the number of students who participated in Football: ");
        int footballCount = scanner.nextInt();
        scanner.nextLine();  // Consume the newline character
        
        System.out.println("Enter the names of students who participated in Football:");
        for (int i = 0; i < footballCount; i++) {
            String playerName = scanner.nextLine();
            footballPlayers.add(playerName);
        }

        // Taking input for cricket players
        System.out.print("Enter the number of students who participated in Cricket: ");
        int cricketCount = scanner.nextInt();
        scanner.nextLine();  // Consume the newline character
        
        System.out.println("Enter the names of students who participated in Cricket:");
        for (int i = 0; i < cricketCount; i++) {
            String playerName = scanner.nextLine();
            cricketPlayers.add(playerName);
        }

        // List to store the core team (common players in both events)
        ArrayList<String> sportsCoreTeam = new ArrayList<>();

        // Find common players between the two events
        for (String footballPlayer : footballPlayers) {
            if (cricketPlayers.contains(footballPlayer)) {
                sportsCoreTeam.add(footballPlayer);  // Add common player to the core team list
            }
        }

        // Display the core team
        if (sportsCoreTeam.isEmpty()) {
            System.out.println("No common players found. No core team.");
        } else {
            System.out.println("\nSports Core Team (Players who participated in both Football and Cricket):");
            for (String player : sportsCoreTeam) {
                System.out.println(player);
            }
        }
    }
}
