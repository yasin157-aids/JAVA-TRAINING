package day2;

import java.util.Scanner;
public class day2ex3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("Enter your citizenship");
        String citizenship = sc.next();
        if(age>=18 ){
            if(citizenship.equals("Indian")){
                System.out.println("You are eligible to vote");
            }else{
                System.out.println("You are not eligible to vote");
            }
        }else{
            System.out.println("You are not eligible to vote");
        }
       
        sc.close();
       
    }
}
