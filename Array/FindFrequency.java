import java.util.*;
public class FindFrequency {
    public static void main(String[] args) {
        int[] arr = {3,2,4,6,5,7,8,1,3,2,5,5,3,6,3,5,3};
        Scanner sc = new Scanner(System.in);
        System.out.print("enter element : ");
        int ele = sc.nextInt();
        // int ans = FindFrequency(arr,ele);
        // System.out.println("The element has been taken by the user is repeating : "+ans+ " times");
        int count = 0;
        for(int i = 0; i < arr.length;i++){
            if(ele == arr[i]){
                count++;
            }
        }
        System.out.println("Total freaquency of taken element is : "+count);
    }
    // public static int FindFrequency(int[] arr,int ele){
    //     int count = 0;
    //     for(int i = 0; i<arr.length;i++){
    //         if(ele == arr[i]){
                
    //             count++;
                
    //         }
            
    //     }
    //     return count;
    // }
    
}
