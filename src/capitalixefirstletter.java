import java.util.*;
public class capitalixefirstletter {
 public static void main(String[]args) {
     Scanner sc = new Scanner(System.in);
     String str = sc.nextLine();
     char[] ch = str.toCharArray();
     for (int i = 0; i < ch.length; i++) {
        if(ch[0]>='a'&&ch[0]<='z'){
            ch[0]=(char)(ch[0]-32);
        }System.out.print(ch[i]);
     }
 }
}

