package day3;

public class skip5 {
    public static void main(String[] args) {
        int i;
        for(i=1;i<=30;i++){
            if(i%5==0){
                continue;
            }
            System.out.println(i);
            
        }
    }
}
