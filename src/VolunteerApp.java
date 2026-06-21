import java.util.ArrayList;
import java.util.Scanner;

public class VolunteerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> volunteers = new ArrayList<>();  // List to hold volunteer names
        
        while (volunteers.size() < 15) {
            // Prompt the user for a volunteer's name
            System.out.print("Enter the name of volunteer #" + (volunteers.size() + 1) + ": ");
            String name = scanner.nextLine();
            
            // Add the name to the ArrayList
            volunteers.add(name);
            
            // Check if the maximum number of volunteers has been reached
            if (volunteers.size() == 15) {
                System.out.println("No more candidates allowed as volunteers. Thank you.");
                break;  // Exit the loop once the limit is reached
            }
        }

        // Optionally, you can print the list of volunteers
        System.out.println("\nList of volunteers:");
        for (String volunteer : volunteers) {
            System.out.println(volunteer);
        }
    }
}


