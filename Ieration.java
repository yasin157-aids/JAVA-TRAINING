package day17;
import java.util.*;
public class Ieration {
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("Yakesh");
        students.add("Yasin");
        students.add("Pratheebha");
        students.add("Rass");
        Iterator<String> str = students.iterator();
        while(str.hasNext()){
            String name = str.next();
            if(name.equals("Yasin")){
                str.remove();
            }
        }
        System.out.print("Updated students list:");
        System.out.print(students);
    }
}