public class IT26102747Lab8Q2 {
    public static void main(String[] args) {

        int[] A = {10, 20, 30, 40, 50};
        int[] B = {34, 67, 12, 89, 12};
        int[] C = new int[5];

        // Add corresponding elements
        for (int i = 0; i < 5; i++) {
            C[i] = A[i] + B[i];
        }

        // Print array A
        System.out.println("A Array Contents:");

        for (int i = 0; i < 5; i++) {
            System.out.print(A[i] + " ");
        }

        // Print array B
        System.out.println("\n\nB Array Contents:");

        for (int i = 0; i < 5; i++) {
            System.out.print(B[i] + " ");
        }

        // Print array C
        System.out.println("\n\nC Array Contents (A + B):");

        for (int i = 0; i < 5; i++) {
            System.out.print(C[i] + " ");
        }
    }
}