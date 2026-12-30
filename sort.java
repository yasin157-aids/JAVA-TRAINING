package day17;
import java.util.*;
public class sort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> num= new ArrayList<>();
        for(int i =0;i<5;i++){
            num.add(sc.nextInt());
        }
        Collections.sort(num);
        System.out.println("\nAscending:"+num);
        Collections.sort(num, Collections.reverseOrder());
        System.out.println("\nDescending:"+num);
    }
}
