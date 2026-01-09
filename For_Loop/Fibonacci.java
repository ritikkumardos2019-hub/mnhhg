import java.util.*;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n= sc.nextInt();
        int FT = 0;
        int ST = 1;
        for(int i = 1;i<=n;i++){
            int TT=FT+ST;
            System.out.println(FT);
            FT = ST;
            ST = TT;
        }
        
        }
    }
    

