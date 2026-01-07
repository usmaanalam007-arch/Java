import java.util.*;
public class binarydigitpalindromecheck {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    String binary=Integer.toBinaryString(n);
    String rbin=new StringBuilder(binary).reverse().toString();
    if(binary.equals(rbin)){
        System.out.println("Its binary is Palindrome");
    }else{
        System.out.println("Its binary is not Palindrome");
    }
}
}
