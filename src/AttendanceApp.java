import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class AttendanceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ArrayLists for marking attendance of Division A and Division B
        ArrayList<String> divisionA = new ArrayList<>();
        ArrayList<String> divisionB = new ArrayList<>();

        // Taking attendance for Division A
        System.out.println("Enter the number of students present in Division A:");
        int nA = scanner.nextInt();
        scanner.nextLine();  // To consume the newline character

        System.out.println("Enter the names of students present in Division A:");
        for (int i = 0; i < nA; i++) {
            String name = scanner.nextLine();
            divisionA.add(name);
        }

        // Taking attendance for Division B
        System.out.println("Enter the number of students present in Division B:");
        int nB = scanner.nextInt();
        scanner.nextLine();  // To consume the newline character

        System.out.println("Enter the names of students present in Division B:");
        for (int i = 0; i < nB; i++) {
            String name = scanner.nextLine();
            divisionB.add(name);
        }

        // Consolidating both divisions' attendance into one list (removing duplicates)
        HashSet<String> consolidatedSet = new HashSet<>();
        consolidatedSet.addAll(divisionA);
        consolidatedSet.addAll(divisionB);

        // Convert the HashSet back to an ArrayList for displaying the final list
        ArrayList<String> consolidatedList = new ArrayList<>(consolidatedSet);

        // Display the consolidated list of students present for the event
        System.out.println("\nConsolidated List of Students Present for the HR Meet:");
        for (String student : consolidatedList) {
            System.out.println(student);
        }
    }
}


