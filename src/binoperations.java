import java.util.*;
public class binoperations {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int a=Integer.bitCount(n);
    int b=Integer.numberOfTrailingZeros(n);
    int c=31-Integer.numberOfLeadingZeros(n);
    System.out.println(a+"#"+b+"#"+c);
    }
}
