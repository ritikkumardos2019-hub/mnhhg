import java.util.*;
public class AllPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        
        for (int i =n; i < m; i++){
            int num = i;
            boolean flag = true;
        }
        for(int j = 2; j<=n-1;j++){
            if(n % j == 0){
                boolean flag = false;
                break;
            }
            
        }
        if(true){
            System.out.println(num);
        }
        
    }
    
}
