
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class TechnologyCountApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> technologies = new ArrayList<>();  // List to store technology choices

        // Input technologies from 15 students
        for (int i = 1; i <= 15; i++) {
            System.out.print("Enter the technology for student #" + i + ": ");
            String technology = scanner.nextLine();
            technologies.add(technology);
        }

        // Sort the technologies list to make counting easier
        Collections.sort(technologies);

        // Use a HashMap to count occurrences of each technology
        HashMap<String, Integer> techCount = new HashMap<>();

        // Count the frequency of each technology
        for (String tech : technologies) {
            techCount.put(tech, techCount.getOrDefault(tech, 0) + 1);
        }

        // Display the count for each technology
        System.out.println("\nTechnology Count:");
        for (String tech : techCount.keySet()) {
            System.out.println(tech + ": " + techCount.get(tech));
        }
    }
}
