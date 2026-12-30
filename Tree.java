package day17;
import java.util.*;
public class Tree {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> price =new TreeSet<>();
        System.out.println("Enter the price:");
        for(int i = 1;i<=5;i++){
            price.add(sc.nextInt());
        }
        System.out.println("------------");
        System.out.println("Largest: "+price.last());
        System.out.println("Smallest: "+price.first());
        System.out.println("Ascending: "+price);
        System.out.println("Descending : "+price.descendingSet());
    }
}
