import java.util.*;
public class Pattern_2 {
    public static void main(String[] args) {
        // *           * 
        //    *     *
        //       *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int nst = 2*n-1;
        for(int row = 1;row<=n;row++){
            for(int sp = 1;sp<=row -1;sp++){
                System.out.print("   ");
            }
            for(int st = 1;st<=nst;st++){
                if(st == 1||st == nst){
                    System.out.print(" "+"*"+" ");
                }else{
                    System.out.print(" "+" "+" ");
                }
            }
            System.out.println();
            if(row<n){
                nst-=2;
            }
        }

    }
    
}
