
package day16;
import java.util.ArrayList;
import java.util.Scanner;
public class practice_34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> salaries = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            int s = sc.nextInt();
            salaries.add(s);
        }
        System.out.println("Employee salaries: " + salaries);
        System.out.println("Number of salaries: " + salaries.size());
        System.out.println("Contains 25000: " + salaries.contains(25000));
        System.out.println("Salary at index 2: " + salaries.get(2));
        salaries.set(2,65476);
        System.out.println("After updating 3rd salary: " + salaries);
        salaries.remove(1);
        System.out.println("After removing 2nd salary: " + salaries);
        sc.close();
    }
}




