import java.util.Scanner;

public class butterfly {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for one half (n): ");
        int n = sc.nextInt(); // n determines the size of the pattern
        sc.close();

        // Upper half of the butterfly
        for (int i = 1; i <= n; i++) {
            // First set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces in the middle
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // Second set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next line 
        }

        // Lower half of the butterfly (mirror image of the upper half)
        for (int i = n; i >= 1; i--) { // Start from n down to 1
            // First set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces in the middle
            int spaces = 2 * (n - i);
            for (int j = 1; j <= spaces; j++) {
                System.out.print(" ");
            }

            // Second set of stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }
    }
}
