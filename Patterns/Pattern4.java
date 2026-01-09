import java.util.*;
public class Pattern4 {
    public static void main(String[] args) {
//   *  * *  *  *
//     *  *  *  *
//        *  *  *
//           *  *
//              *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();

        for(int row = 1;row<=n;row++){
            for(int sp = 1;sp<=row-1;sp++){
                System.out.print("   ");
            }
            for(int st= 1;st<=(n+1)-row;st++){
                System.out.print(" * ");

            }
            System.out.println();
                
            
        }
    }
    
}
