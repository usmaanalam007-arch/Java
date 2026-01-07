import java.util.Scanner;

public class areaofcircle {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double r=sc.nextDouble();
        double area=Math.PI*r*r;
        double circumference=2*Math.PI*r;
        System.out.printf(" area: %.3f",area);
        System.out.println();
        System.out.printf(" cc: %.3f",circumference);
    }
}
