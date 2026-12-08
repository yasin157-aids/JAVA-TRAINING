public class logical {
    public static void main(String[] args){
        int bp=120;
        double sg = 85.76;
        System.out.println(bp>100&&sg>80);
        System.out.println(bp>100||sg<80);
        System.out.println(!(bp>100));
        System.out.println("-------Other method--------");
        
        int attendance = 80;
        boolean feespaid = true;
        System.out.println(attendance>75&&feespaid);
        boolean hassid = true;
        boolean hasspas= true;
        System.out.println(hassid||hasspas);
        boolean isabsent = false;
        System.out.println(!isabsent);




    }
    

}
