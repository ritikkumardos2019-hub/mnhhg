import java.util.*;
public class Pattern40{
    public static void main(String[] args) {
//  1 
//  1  2  1
//  1  2  3  2  1
//  1  2  3  4  3  2  1
//  1  2  3  4  5  4  3  2  1
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int nst = 1;
        for(int row = 1;row<=n;row++){
            int val = 1;
            for(int st = 1;st<=nst;st++){
                System.out.print(" "+val+" ");
                if(st<row){
                    val++;
                }else{
                    val--;
                }
            }
            System.out.println();
            nst+=2;
            

            
        }
    }
}