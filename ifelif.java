package day2;
import java.util.Scanner;
public class ifelif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        System.out.println("Enter your mark:");
        int mark=sc.nextInt();
        if(mark>=95 && mark<=100){
            System.out.println("Grade A");
        }else if (mark>85){
            System.out.println("Grade B");
        }else if(mark>=75) {
            System.out.println("Grade c");
        }else if(mark>=65){
            System.out.println("Grade D");
        }else if(mark>=35){
            System.out.println("Grade E");
        }else{
            System.out.println("you are fail");
        }

    }
    
}
