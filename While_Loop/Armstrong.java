import java.util.*;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int original = n;
        int sum = 0;
        while(n > 0){
            int ld = n % 10;
            sum = sum + ld * ld * ld;
            n = n / 10;
        
        }
        if(sum == original){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }
    
}
