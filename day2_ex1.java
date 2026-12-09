package day2;
import java.util.Scanner;
public class day2_ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE AMOUNT:");
        int amount = sc.nextInt();
        System.out.println("Enter the membership type");
        String membershipType = sc.next();
        if(amount>=5000){
            if(membershipType.equals("Premium")){
                System.out.println(" 20%discount." + "The final amount is: " + (amount - (amount * 0.2)));
            }else{
                System.out.println(" 10%discount." + "The final amount is: " + (amount - (amount * 0.1)));
            }
        }    
        else{
            if(amount>=2000&&amount<5000){
                System.out.println(" 5%discount." + "The final amount is: " + (amount - (amount * 0.05)));
            }else{
                System.out.println("No discount." + "The final amount is: " + amount);
            }    
        }
        sc.close();
    }
}
