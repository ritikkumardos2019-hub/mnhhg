import java.util.*;
public class Pattern15 {
    public static void main(String[] args) {
// 1 
// 2 6
// 3 7 10
// 4 8 11 13
// 5 9 12 14 15
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        for(int row = 1; row<=n;row++){
            int diff = n-1;
            int print = row;
            for(int st = 1;st<=row;st++){
                System.out.print(print+" ");
                print = print + diff;
                diff--;
            }
            System.out.println();
        }
    }
    
}
