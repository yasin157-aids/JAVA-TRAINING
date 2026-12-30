package day16;
import java.util.*;
public class exercise3 {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        String input =sc.nextLine();
        String[] numbers=input.split(" ");
        List<Integer> validNumbers=new ArrayList<>();
        boolean hasInvalid=false;
        for(String num:numbers){
            try{
                validNumbers.add(Integer.parseInt(num));
            }
            catch(NumberFormatException e){
                hasInvalid=true;
                System.out.println("Invalid input: "+num);
            }
        }
        if(validNumbers.isEmpty()){
            System.out.println("No valid intergers to caculate average.");
        }else{
            double sum=0;
            for(int number:validNumbers){
                sum+=number;
            }
            double average=sum/validNumbers.size();
            System.out.println("Average: "+average);
        }
        sc.close();
    }
}    






























