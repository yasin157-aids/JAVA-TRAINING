package day17;
import java.util.*;
class students implements Comparable<students>{
    int id;
    String name;
    int marks;
    students(int marks, String name,int id){
        this.name=name;
        this.marks=marks;
        this.id=id;
    }
    public int compareTo(students s){
        return this.id-s.id;
    }
}
public class Compare{
    public static void main(String[] args){
        ArrayList<students> students = new ArrayList<>();
        students.add(new students(3, "Yasin", 300));
        students.add(new students(1, "Pratheebha", 500));
        students.add(new students(2, "Yakesh", 100));
        
        Collections.sort(students);
        System.out.println("Students sorted by id:");
        for(students s : students){
            System.out.println(s.marks + " - " + s.name+" - " + s.id);
        }
    }
}