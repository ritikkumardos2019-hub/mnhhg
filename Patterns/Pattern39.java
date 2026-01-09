import java.util.*;
public class Pattern39 {
    public static void main(String[] args) {
//              * 
//           *     *
//        *           *
//     *                 *
//  *                       *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int nsp = n-1;
        int nst = 1;
        for(int row = 1;row<=n;row++){
            for(int sp = 1;sp<=nsp;sp++){
                System.out.print("   ");
            }
            for(int st = 1;st<=nst;st++){
                if(st == 1 ||st == nst  ){
                    System.out.print(" "+"*"+" ");
                }else{
                    System.out.print(" "+" "+" "); 
                }
            }
            System.out.println();
            if(row<n){
                nsp--;
                nst+=2;
            }else{
                System.out.println("");
            }
                
            
        
                
            
        }
    }
    
}
