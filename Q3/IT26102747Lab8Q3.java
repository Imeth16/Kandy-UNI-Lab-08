import java.util.Scanner;

public class IT26102747Lab8Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[6];

        // Input 6 positive numbers
        for (int i = 0; i < 6; i++) {

            System.out.print("Enter a Positive Number (" +
                             (i + 1) + "/6): ");

            int num = input.nextInt();

            if (num <= 0) {
                System.out.println(
                    "Error: Please Enter ONLY Positive Numbers"
                );
                i--;
            } else {
                numbers[i] = num;
            }
        }

        // Find the maximum number
        int max = numbers[0];

        for (int i = 1; i < 6; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        // Print array contents
        System.out.println("\nArray Contents:");

        for (int i = 0; i < 6; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Print maximum number
        System.out.println("\nThe Maximum Number Entered: " + max);

        input.close();
    }
}