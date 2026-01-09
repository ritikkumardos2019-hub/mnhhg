import java.util.*;
public class Pattern14 {
    public static void main(String[] args) {
// 1 
// 2 3
// 4 5 6
// 7 8 9 10
// 11 12 13 14 15
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int count = 1;
        for(int row = 1;row <= n;row++){
            for(int num = 1;num<=row;num++){
                System.out.print(count+" ");
                count++;
            }
            System.out.println();
        }
    }
    
}
