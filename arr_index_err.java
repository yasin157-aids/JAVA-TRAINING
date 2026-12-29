public class arr_index_err {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        try {
            int result=10/2;
            System.out.println(arr[4]);
            System.out.println(result);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds");
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero");
        } finally {
            System.out.println("Execution completed");
        }
    }
}
