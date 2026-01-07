import java.util.*;
public class harshadnumber {
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int range=sc.nextInt();
    for(int i=1;i<=range;i++){
        int temp=i;
        int num=i;
        int sum=0;
        while(temp>0){
            int dig=temp%10;
            sum+=dig;
            temp=temp/10;
        }if (num%sum == 0) {
            System.out.print(num + " ");
        }
    }
}
}
