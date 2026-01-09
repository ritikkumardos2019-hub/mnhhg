
import java.util.*;
public class Voting{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter ages :");
        int age = sc.nextInt();
        if(age >=18){
            System.out.println("can vote");
        }else{
            System.out.println("cannot vote");
        }
    }
}