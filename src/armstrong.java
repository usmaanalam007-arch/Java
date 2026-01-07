public class armstrong {
public static void main(String[]args){
    for(int i=1;i<=100;i++){
        int og=i;
        int sum=0;
        int c=0;
        int temp=i;
        while(temp>0){
            c++;
            temp=temp/10;
        }
        temp=i;
        while(temp>0){
            int dig=temp%10;
            sum+=Math.pow(dig,c);
            temp=temp/10;
        }
        if(sum==og){
            System.out.println(og);
        }
    }
}
}

