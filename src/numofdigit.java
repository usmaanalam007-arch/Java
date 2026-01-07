public class numofdigit
{
    public static void main(String[] args) {
        System.out.println("Hello World");
        int n=1000;
        int c=0;
        while(n>0){
            int dig=n%10;
            c++;
            n=n/10;

        }System.out.println(c);
    }
}