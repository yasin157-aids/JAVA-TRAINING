package day17;
import java.util.*;
public class Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<String> subjects = new ArrayList<>();
        for(int i=0;i<5;i++){
            subjects.add(sc.nextLine());
        }
        ListIterator<String> str = subjects.listIterator();
        System.out.println("\nForward Direction:");

        while (str.hasNext()) {
            System.out.println(str.next());
        }
        System.out.println("\nBackward Direction:");
        while(str.hasPrevious()){
            System.out.println(str.previous());
        }
    }
    
}
