package day17;
import java.util.*;
public class Hash {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HashSet<String> name= new HashSet<>();
        System.out.println("Enter the courses:");
        for(int i = 1;i<=4;i++){
            name.add(sc.nextLine());
        }
        System.out.println(name.contains("Java"));
        name.remove(2);
        System.out.println(name);
        System.out.println("Total number of courses are: " +name.size());
    }
}
