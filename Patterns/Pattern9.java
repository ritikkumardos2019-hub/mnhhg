import java.util.*;
public class Pattern9 {
    public static void main(String[] args) {
//              * 
//           *  *
//        *  *  *
//     *  *  *  *
//  *  *  *  *  *
//     *  *  *  *
//        *  *  *
//           *  * 
//              *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int nsp = n-1;
        int nst = 1;
        for(int row = 1;row<=2*n-1;row++){
            for(int sp = 1;sp<=nsp;sp++){
                System.out.print("   ");
            
            }
            for(int st = 1;st<=nst;st++){
                System.out.print(" * ");
            }
            System.out.println();
            if(row<n){
                nsp--;
                nst++;
            }
            else{
                nsp++;
                nst--;
            }
        }
    }
    
}
