import java.util.*;
public class Pattern12 {
    public static void main(String[] args) {
// 1 
// 2 2
// 3 3 3
// 4 4 4 4
// 5 5 5 5 5
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        for(int row = 1;row<=n;row++){
            for(int num = 1;num<=row;num++){
                System.out.print(row+" ");
            }
            System.out.println();
        }
    }
    
}
