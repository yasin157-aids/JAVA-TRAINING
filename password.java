import java.util.*;

public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        if (password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        } else {
            System.out.println("Password is valid");
        }
        sc.close();
    }
}
