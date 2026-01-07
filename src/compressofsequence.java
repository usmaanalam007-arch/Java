
import java.util.*;
public class compressofsequence {
public static void main(String[]args) {
    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    StringBuilder ans = new StringBuilder();
    int c = 1;
    for (int i = 1; i < str.length(); i++) {
        if (str.charAt(i) == str.charAt(i-1)){
            c++;
        }else{
            ans.append(str.charAt(i-1)).append(c);
            c=1;
        }
    }ans.append(str.charAt(str.length()-1)).append(c);
    System.out.println(ans.toString());
   }
}
