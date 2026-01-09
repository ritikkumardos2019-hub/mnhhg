
import java.util.*;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int FT = 0;
        int ST = 1;
        int i = 1;
        while(i <= n){
            int TT = FT + ST;
            System.out.println(FT);
            FT = ST;
            ST = TT;
            i++;
        }
    }
    
}
