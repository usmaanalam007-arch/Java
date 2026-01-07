//sum of factorial of digit equal to og num
//ex: 1!+4!+5!=145
import java.util.*;

public class specialnuminrange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int range = sc.nextInt();

        for (int i = 1; i <= range; i++) {
            int og = i;
            int temp = i;
            int sum = 0;

            while (temp > 0) {
                int dig = temp % 10;

                int fact = 1;
                for (int j = 1; j <= dig; j++) {
                    fact *= j;
                }

                sum += fact;
                temp /= 10;
            }
            if (sum == og) {
                System.out.print(og + " ");
            }
        }
    }
}

