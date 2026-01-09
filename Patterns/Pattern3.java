import java.util.*;
public class Pattern3 {
    public static void main(String[] args) {
//              * 
//           *  *
//        *  *  *
//     *  *  *  *
//  *  *  *  *  *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        

        for(int row = 1;row<=n;row++){
            for(int sp = 1;sp<=n-row;sp++){
                System.out.print("   ");
            }
            for(int st = 1;st<=row;st++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    
}
