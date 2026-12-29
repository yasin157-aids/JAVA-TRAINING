import java.util.Scanner;

public class exercise2 {
    static void divide(int a, int b) throws ArithmeticException {
        if(b==0){
            throw new ArithmeticException("Division by zero is not allowed.");
        } else {
            int result = a / b;
            System.out.println("Result: " + result);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        try {
            divide(num1, num2);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
