import java.util.*;
public class CalculatePercentage {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter physics marks : ");
        int phy = sc.nextInt();
        System.out.print("Enter chemistry marks : ");
        int chem = sc.nextInt();
        System.out.print("Enter biology marks : ");
        int bio = sc.nextInt();
        System.out.print("Enter mathematics marks : ");
        int math = sc.nextInt();
        System.out.print("Enter computer marks : ");
        int comp = sc.nextInt();
        int per = (phy + chem + bio + math + comp)/5;
        if(per >= 90){
            System.out.println("grade A : "+per);
        }else if(per >= 80){
            System.out.println("grade B : "+per);
        }else if(per >= 70){
            System.out.println("grade C : "+per);
        }else if(per >= 60){
            System.out.println("grade D : "+per);
        }else if(per >= 40){
            System.out.println("grade E : "+per);
        }else{
            System.out.println("grade F : "+per);
        }
    }
}
