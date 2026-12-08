public class exampleavgandsum {
    public static void main(String[] args){
        int[]  marks = {97,89,70,68,98};  
        int sum = marks[0] + marks[1] + marks[2] + marks[3] + marks[4];
        System.out.println( sum);
        double average = (double)sum/5;
        System.out.println(average);
        
    }
}
