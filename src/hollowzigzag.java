import java.util.*;

public class hollowzigzag {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= n; j++) {

                // Top row: stars where (j-2) % 4 == 0
                if (i == 1 && (j - 2) % 4 == 0) {
                    System.out.print("* ");
                }
                // Middle row: stars at j = 1,3,5,7,9...
                else if (i == 2 && j % 2 == 1) {
                    System.out.print("* ");
                }
                // Bottom row: stars where (j-0) % 4 == 1
                else if (i == 3 && (j - 1) % 4 == 0) {
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
