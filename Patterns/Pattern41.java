import java.util.*;
public class Pattern41 {
    public static void main(String[] args) {
// A B C D 
// A B C D 
// A B C D 
// A B C D 
        Scanner sc = new Scanner(System.in);
        System.out.println("enter character :");
        
        char ch = sc.next().charAt(0);
        
        int nst = 68;
        for(int row = 65;row<=ch-1;row++){
            for( ch =65;ch<=nst;ch++ ){
                System.out.print(ch+" ");
            }
            System.out.println();
        }
    }
    
}
