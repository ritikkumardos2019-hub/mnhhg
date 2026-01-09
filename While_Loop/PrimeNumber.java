
import java.util.*;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int  n = sc.nextInt();
        boolean flag  = true;
        int i = 2;
        while(i < n){
            if(n % i == 0){
                flag = false;
                break;

            }
            i++;
        }
        if(flag){
            System.out.println("prime number");
        }else{
            System.out.println("not prime number");
        }

    }
    
}
