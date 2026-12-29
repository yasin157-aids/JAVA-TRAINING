public class main {
    public static void main(String[] args){
        try{
            int result=10/0;
            System.out.println("Result is: "+result);
        }
        catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed");
        }
        finally{
            System.out.println("Execution completed");
        }
    }
}
