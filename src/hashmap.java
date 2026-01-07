import java.util.*;
public class hashmap {
    public static void main(String[] args) {
        HashMap<Integer,String> data=new HashMap<>();
        data.put(1,"Usmaan");
        data.put(2,"Sathish");
        data.put(3,"Yagav");
        data.put(4,"Rasi");
        data.put(5,"Alam");
        System.out.println(data.get(1));
        System.out.println(data);
        System.out.println(data.keySet());
        data.remove(1);
        System.out.println(data);
        System.out.println(data.containsKey(5));
        System.out.println(data.entrySet());
        data.replace(2,"Alam");
        System.out.println(data.get(2));
        System.out.println(data.size());
        HashMap<Integer,String> data2=new HashMap<>();
        data2.putAll(data);
        System.out.println(data2);
        
    }
}

