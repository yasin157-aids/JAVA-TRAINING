
package day4;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int sum = 0;
        int count = 0;
        int original = n;
        int temp;

        if (n < 0) {
            System.out.println("Not an Armstrong");
        }
        else {
            temp = n;

            do {
                count++;
                temp = temp / 10;
            } while (temp != 0);

    
            temp = n;

            do {
                int digit = temp % 10;
                sum = sum + (int)Math.pow(digit, count);
                temp = temp / 10;
            } while (temp != 0);


            if (sum == original) {
                System.out.println(original + " is an Armstrong");
            }
            else {
                System.out.println(original + " is not an Armstrong");
            }
        }

        sc.close();
    }
}
