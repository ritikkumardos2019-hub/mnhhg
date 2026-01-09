import java.util.*;
public class ArmstrongOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int original = n;
        int sum = 0;
        for(int i = n;i>0; i = i /10){
            
        
            int ld = i % 10;
            sum = sum + (ld*ld*ld);
            
        }
        if(sum == original){
            System.out.println("armstrong number");
        }else{
            System.out.println("not armstrong number");
        }
    }
    
}
