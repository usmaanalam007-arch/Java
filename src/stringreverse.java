import java.util.*;
public class stringreverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num = sc.nextInt();
        // convert int → string
        String str = String.valueOf(num);
        // reverse the string
        String revStr = new StringBuilder(str).reverse().toString();
        // convert reversed string → int
        int revInt = Integer.parseInt(revStr);
        System.out.println("Original: " + num);
        System.out.println("Reversed int: " + revInt);
    }
}
//import java.util.*;
//public class Main
//{
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        String str=sc.nextLine();
//        String str2=new StringBuilder(str).reverse().toString();
//        System.out.println(str2);
//    }
//}
