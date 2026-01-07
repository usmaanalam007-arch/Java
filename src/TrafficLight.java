import java.util.Scanner;

public class TrafficLight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // take number of cycles from user
        System.out.print("Enter number of cycles: ");
        int n = sc.nextInt();

        for (int cycle = 1; cycle <= n; cycle++) {
            System.out.println("Cycle " + cycle + ":");

            // Red for 3 seconds
            for (int i = 1; i <= 3; i++) {
                System.out.println("Red - " + i + " sec");
            }

            // Yellow for 1 second
            for (int i = 1; i <= 1; i++) {
                System.out.println("Yellow - " + i + " sec");
            }

            // Green for 2 seconds
            for (int i = 1; i <= 2; i++) {
                System.out.println("Green - " + i + " sec");
            }

            System.out.println(); // blank line between cycles
        }

        sc.close();
    }
}