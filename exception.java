import java.io.*;

public class exception {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("test.txt");
            System.out.println("File opened successfully");
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found");
        } finally {
            System.out.println("Execution completed");
        }
    }
}
