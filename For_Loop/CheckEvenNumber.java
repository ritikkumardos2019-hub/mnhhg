import java.util.*;
public class CheckEvenNumber {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number :");
        int n =sc.nextInt();
        // for(int i = 2 ;i <= n;i += 2){
        //     System.out.println (i);
        // }
        for(int i = 1; i <= n; i += 1){
            if(i % 2==0){
                
                System.out.println(i);
            }
        }
    }
    
}
