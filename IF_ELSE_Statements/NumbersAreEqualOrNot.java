import java.util.*;
public class NumbersAreEqualOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt(); 
        System.out.print("Enter third number : ");
        int c = sc.nextInt();
        if(a == b && a == c){
            System.out.println("numbers are equal");
        }else{
            System.out.println("numbers are not equal");
        }
    }
    
}
