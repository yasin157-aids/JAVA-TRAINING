package day17;
import java.util.*;
public class maping {
    public static void main(String[] args) {
        Map<Integer , String> name= new HashMap<>();
        name.put(1,"Yasin");
        name.put(2,"pratheebha");
        name.put(3,"Yakesh");
        System.out.println("Display all the elements:");
        for(Map.Entry<Integer,String> entry : name.entrySet()){
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }    
            System.out.println(name.get(2));
            System.out.println(name.containsKey(3));
            name.put(2,"Raswanth");
            System.out.println(name.get(4));
        

        
    }    
}
