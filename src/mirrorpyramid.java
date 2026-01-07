import java.util.*;
public class mirrorpyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int start = 1;
        for (int i = 1; i <= n; i++) {
            int num = start;
            for (int j = 1; j <= i; j++) {
                System.out.print(num+" ");
                num++;
            }
            start = num;
            System.out.println();
        }
        start -= n;
        for (int i = n; i >= 1; i--) {
            int num = start;
            for (int j = 1; j <= i; j++) {
                System.out.print(num+" ");
                num++;
            }
            start -= (i - 1);
            System.out.println();
        }
    }
}