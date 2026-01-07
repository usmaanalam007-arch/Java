import java.util.*;
public class palindrome {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int og=n;
    int rev=0;
    if(n<=0){
        System.out.println("False");
        return;
    }while (n>0){
        rev=(rev*10)+(n%10);
        n=n/10;
    }
    System.out.println("the output is "+rev);
    if(rev==og){
        System.out.println("its palindrome");
    }else{
        System.out.println("its not an palindrome");
    }
}
}
