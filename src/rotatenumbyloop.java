import java.util.*;
public class rotatenumbyloop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int temp=n;
        int c=0;
        while (temp>0){
            int dig=temp%10;
            c++;
            temp= temp/10;
        }
        int lastdigit= (int) ((int)n % (Math.pow(10,k)));
        int d=(c-k);
        int firstpart= (int)n/((int)Math.pow(10,k));
        lastdigit= (int) ((int)lastdigit*(Math.pow(10,d)));
        int ans=lastdigit+firstpart;
        System.out.println(ans);

    }
}