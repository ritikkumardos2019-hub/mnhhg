import java.util.*;
public class Patter25{
    public static void main(String[] args) {
//  *           * 
//  *           *
//  *           *
//  *           *
//  *  *  *  *  *
        Scanner sc =new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        for(int row = 1;row<=n;row++){
            for(int col = 1;col<=n;col++){
                if(row == n || col == 1 || col == n ){
                
                
                    System.out.print(" "+"*"+" ");
                }else{
                    System.out.print(" "+" "+" ");
                }
            }
            System.out.println();
        }
    }

}
