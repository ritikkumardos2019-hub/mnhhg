import java.util.*;
public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc .nextInt();
        
        int mult ;
        for( int i = 1; i <= 10; i++){
            mult = (n * i);
            System.out.println(n+"x"+i+"="+(mult));
            
        }
    }    
}        
        
    
    

