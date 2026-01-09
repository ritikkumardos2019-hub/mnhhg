import java.util.*;
public class Pattern5 {
    public static void main(String[] args) {
//              * 
//           *  *  *
//        *  *  *  *  *
//     *  *  *  *  *  *  *
//  *  *  *  *  *  *  *  *  *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int nst = 1;
        for(int row = 1;row<=n;row++){
            for(int sp = 1;sp<=n-row;sp++){
                System.out.print("   ");
            }
            // for(int st = 1;st<=2*row-1;st++){
            //     System.out.print(" * ");
            // }
            for(int st = 1;st<=nst;st++){
                System.out.print(" * ");
            }
            System.out.println();
            nst += 2;
        }
    }
    
}
