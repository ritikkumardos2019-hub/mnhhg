import java.util.*;
public class MultipleOf_5And_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        if(n % 5 == 0 && n % 7 == 0){
            System.out.println("number is multiple of 5 and 7");
        }else{
            System.out.println("number is not multiple of 5 and 7");
        }
        
    }
    
    
}
