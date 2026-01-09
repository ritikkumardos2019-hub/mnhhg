import java.util.*;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        boolean flag = true;
        for(int i = 2; i<n; i++){
            if(n % i == 0){
                flag = false;
                break;
            }
        }
        if (flag){
            System.out.println("prime number");
        }
        else{
            System.out.println("not prime");
        }
    }
    
}
