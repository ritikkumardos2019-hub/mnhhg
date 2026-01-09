import java.util.*;
public class Power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int x = sc.nextInt();
        int pow = 1;
        int i = 1;
        while( i <= x){
            pow = pow * n;
            i++;

        }
        System.out.println(pow);
    }
    
}
