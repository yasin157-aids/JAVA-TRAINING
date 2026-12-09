package day2;


import java.util.Scanner;

public class nestedifelse {
    public static void main(String[] args){
        Scanner sc = new  Scanner(System.in);
        System.out.println("Enter your marks: ");
        int mark= sc.nextInt();
        if(mark>=35){
            System.out.println("You are pass");

            if(mark>=90){
                System.out.println("distinction");
            }else{
                System.out.println("first class");
            }
        }else{
            System.out.println("You are fail");
        }
        sc.close();





    }
               

    
}
