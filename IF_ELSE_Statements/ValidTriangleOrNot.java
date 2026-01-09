import java.util.*;
public class ValidTriangleOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first angle : ");
        int a = sc.nextInt();
        System.out.print("Enter second angle : ");
        int b = sc.nextInt();
        System.out.print("Enter third angle : ");
        int c = sc.nextInt();
        int sum = a + b + c;
        if(sum == 180){
            System.out.println("it is a valid triangle");
        }else{
            System.out.println("it is not a valid triangle");
        }
    }
    
}
