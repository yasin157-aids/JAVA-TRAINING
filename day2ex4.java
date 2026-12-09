package day2;

import java.util.Scanner;
public class day2ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your numbe1:");
        int num1=sc.nextInt();
        System.out.println("Enter your number2:");
        int num2=sc.nextInt();
        if(num1>num2){
            System.out.println("The number1 is greater");       
        }else{
            System.out.println("The number2 is greater");   
        }
       
        sc.close();
       
    }


}
