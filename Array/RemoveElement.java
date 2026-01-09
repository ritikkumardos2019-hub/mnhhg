import java.util.*;
public class RemoveElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter element : ");
        int ele = sc.nextInt();
        int[] arr = {1,2,3,2,4,5,2,5,4,2};
        
        for(int i = 0; i< arr.length; i++){
            if(ele != arr[i]){
                //continue;
                System.out.print(arr[i]+" ");
            }
            //System.out.print(arr[i]+" ");
        }
    }    
}        
        
        
    
    
    

