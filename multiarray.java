package day6;
import java.util.Scanner;
public class multiarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of block:");
        int block = sc.nextInt();
        System.out.println("Enter the no of rows:");
        int row = sc.nextInt();
        System.out.println("Enter the no of columns:");
         int column = sc.nextInt();
        int[][][] arr= new int[block][row][column];
        System.out.println("Enter your numbers:");
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k =0;k<column;k++){
                   arr[i][j][k]=sc.nextInt();
                }
                System.out.println();
            }
        }
        for(int i=0;i<block;i++){
            for(int j=0;j<row;j++){
                for(int k =0;k<column;k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("Next block");       
        } 
        sc.close();   
    } 
}
