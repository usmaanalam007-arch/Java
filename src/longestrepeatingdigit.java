import java.util.*;
public class longestrepeatingdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = String.valueOf(n);
        char[] ch = str.toCharArray();

        int max = 0;
        char ans = ' ';
        for (int i = 0; i < ch.length; i++) {
            int count = 0;
            for (int j = 0; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
                ans = ch[i];
            }
        }

        System.out.println("Most repeated digit: " + ans);
        System.out.println("Frequency: " + max);
    }
}