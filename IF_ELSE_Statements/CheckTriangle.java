import java.util.*;
public class CheckTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first side : ");
        int a = sc.nextInt();
        System.out.print("Enter second side : ");
        int b = sc.nextInt();
        System.out.print("Enter third side : ");
        int c = sc.nextInt();
        // if(a == b && a == c){
        //     System.out.println("Equilateral triangle");
        // }else if(a == b || a == c){
        //     System.out.println("Isosceles triangle");
        // }else{
        //     System.out.println("Scalene triangle");
        // }
        if(a == b){   // yahan par do mumkin chiz hai ya to equilateral or ya to isosceles triangle
            if(a == c){
                System.out.println("Equilateral triangle");
            }else{ //(a!=c)
                System.out.println("isosceles triangle");
            }
        }else if(b == c){
            System.out.println("isosceles triangle");
        }else if(a == c){
            System.out.println("isosceles triangle");
        }else{
            System.out.println("scalene triangle");
        }
    }
    
}
