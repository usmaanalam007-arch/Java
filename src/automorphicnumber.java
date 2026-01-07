// if 5 =25 then automorphic
//because 5 is the lastdigit of 25
// same as 25= 625
import java.util.*;
public class automorphicnumber {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int num=n*n;
    int temp=n;
    int c=0;
    while (temp>0){
        int dig=temp%10;
        c++;
        temp= temp/10;
    }
    int lastdigit= (int) ((int)num% (Math.pow(10,c)));
    if(n==lastdigit){
        System.out.println("Number is Automorphic");
    }else{
        System.out.println("Not an Automorphic");
    }
}
}
