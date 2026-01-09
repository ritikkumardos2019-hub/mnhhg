import java.util.*;

public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int x = sc.nextInt();
        int ans = 1;
        for(int i =1;i<=x;i++){
            ans= ans * n;

        }
        System.out.println(ans);
    }
    
}
