import java.util.*;
public class Pattern16 {
    public static void main(String[] args) {
// * * * * * 
// * * * * *
// * * * * *
// * * * * *
// * * * * *
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        for(int row = 1;row<=n;row++){
            for(int st = 1;st<=n;st++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
}
