import java.util.Scanner;

public class IT26102747Lab8Q4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] studentsArray = new int[8];

        // Input 8 positive student IDs
        for (int i = 0; i < 8; i++) {

            System.out.print("Enter Student ID for Student " +
                             (i + 1) + ": ");

            int id = input.nextInt();

            if (id <= 0) {
                System.out.println(
                    "Error: Please Enter ONLY Positive Numbers"
                );
                i--;
            } else {
                studentsArray[i] = id;
            }
        }

        // Input student ID to search
        System.out.print("\nEnter a Student ID to Search: ");
        int searchID = input.nextInt();

        boolean found = false;

        // Search for the student ID
        for (int i = 0; i < 8; i++) {

            if (studentsArray[i] == searchID) {
                found = true;
                break;
            }
        }

        // Display search result
        if (found) {
            System.out.println("\nStudent is Available");
        } else {
            System.out.println("\nStudent is Not Available");
        }

        input.close();
    }
}