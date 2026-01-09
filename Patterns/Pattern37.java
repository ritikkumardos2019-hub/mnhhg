import java.util.*;
public class Pattern37 {
    public static void main(String[] args) {
// 1 2 3 4 5 
// 1 2 3 4
// 1 2 3
// 1 2
// 1
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        for(int row = 1;row<=n;row++){
            for(int num = 1;num <= (n+1)-row;num++){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
    
}
