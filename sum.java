package day3;

public class sum {
    public static void main(String[] args) {
        int i=2;
        int sum=0;
        while(i<=20){
            if(i%2==0){
                sum+=i;
            }
            i++;
                
        }
        System.out.println(sum);  
    }
}
