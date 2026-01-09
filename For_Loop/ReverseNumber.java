import java.util.*;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = n; i > 0;i = i / 10){
            int ld = i % 10;
            sum = sum*10 + ld;
            
        }
        System.out.println(sum);
    }
    
}
