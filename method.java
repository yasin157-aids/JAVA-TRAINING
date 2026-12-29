import java.util.*;

public class method {
    public void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Not eligible to vote");
        }
        System.out.println("Eligible to vote");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        method obj = new method();
        try {
            obj.checkAge(age);
        }
        catch (Exception e) {
            System.out.println("error: " + e.getMessage());
        }
        sc.close();
    }
}