package day2;


import java.util.Scanner;
public class day2ex2 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number: ");
        int num =sc.nextInt();

        if(num%2==0){
            System.out.println("The number is even");
        }else{
            System.out.println("The number is odd");
        }
        sc.close();
    }
    
}
