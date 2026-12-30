package day17;
import java.util.*;
class employee implements Comparable<employee>{
    int empid;
    String name;
    int salary;
    employee(int empid,String name,int salary){
        this.empid=empid;
        this.name=name;
        this.salary=salary;   
    }
    public int compareTo(employee s){
        return this.salary-s.salary;
    }
}
public class compare2{
    public static void main(String[] args){
        ArrayList<employee> employee=new ArrayList<>();
        employee.add(new employee(3, "Yasin", 95000));
        employee.add(new employee(1, "Pratheebha", 75000));
        employee.add(new employee(2, "Yakesh", 60000));
        employee.add(new employee(4,"Rasswanth",78000));
        Collections.sort(employee);
        System.out.println("Students sorted by Salary:");
        for(employee s : employee){
            System.out.println(s.empid + " - " + s.name+" - " + s.salary);
        }
    }
}