package day3;
import java.util.Scanner;
public class menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice ;
        do { 
            System.out.println("1.Biryani");
            System.out.println("2.Fried Rice");
            System.out.println("3.Parotta");
            System.out.println("4.Noodles");
            System.out.println("Enter your feast:");
            choice = sc.nextInt();
            System.out.println("yur order placed");
            System.out.println("----------select---------");
        } while (choice !=0);
        
    }
}
