import java.util.*;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int sum = 0;
        int count = 0;
        while(n > 0){
            int ld = n % 10;
            sum = sum * 10 + ld;
            n = n / 10;
            
            count++;

        }
        System.out.println("total count is= " +count);
        System.out.println(sum);

    }
    
}
