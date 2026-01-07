import java.util.*;
public class encryptionofchar {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        int val=((int) ch)+(i+1);
        char c=(char)val;
        System.out.print(c);
    }
}
}
