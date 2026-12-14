package day6;

import java.util.Scanner;

public class Transpose {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows no:");
        int row =sc.nextInt();
        System.out.println("Enter column no:");
        int column = sc.nextInt();
        int [][] arr= new int[row][column];
        System.out.println("Enter array element:");
        for(int i=0;i<row;i++){
            for(int j = 0;j<column;j++){
                arr[i][j] =sc.nextInt();
            }
        }

        int[][] trans=new int[column][row];
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                trans[j][i]=arr[i][j];
            }
        }
        System.out.println("Normal Matrix");
        for(int i=0;i<row;i++){
            for(int j = 0;j<column;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Transpose Matrix:");
        for(int i =0;i<column;i++){
            for(int j=0;j<row;j++){
                System.out.print(trans[i][j]+" ");
            }
            System.out.println();
        }
    }    
    
}
