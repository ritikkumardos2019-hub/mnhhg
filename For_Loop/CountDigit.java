import java.util.*;
public class CountDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter digit");
        int n = sc.nextInt();
        int count = 0;
        for(int i = n ;i>0; i = i /10){
            System.out.println(count);
            
            count++;
        }    
         System.out.println("total count is :"+count);   
    }
}
        
        
        
    
    

