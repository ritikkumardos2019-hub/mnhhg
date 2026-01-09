import java.util.*;
public class Pattern_1 {
    public static void main(String[] args) {
    
//        * 
//     *  *  *
//  *           *



        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int nsp = n-1;
        int nst = 1;
        for(int row = 1;row<=n;row++){
            for(int sp = 1;sp<=nsp;sp++){
                System.out.print("   ");

            }
            for(int st = 1;st <= nst;st++){
                if(st == 1||st == nst || row ==n/2+1){
                    System.out.print(" "+"*"+" ");
                }else{
                    System.out.print(" "+" "+" ");
                }
            }
            System.out.println();
            if(row<=n){
                nsp--;
                nst+=2;
            }else{
                System.out.println("   ");
            }
        }
    }
    
}
