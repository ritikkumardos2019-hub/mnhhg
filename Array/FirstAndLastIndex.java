import java.util.*;
public class FirstAndLastIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter element : ");
        int ele = sc.nextInt();
        int[] arr = {1,2,8,5,7,5,3,5,8,9,0,};
        for(int i = 0;i<arr.length;i++){
            if(ele == arr[i]){
                System.out.println("first index is : "+i);
                break;
            }
        }
        for(int i = arr.length - 1;i>=0;i--){
            if(ele == arr[i]){
                System.out.print("last index is : "+i);
                break;
            }
        }
        
        // int FirstIndex = findFirstIndex(arr,ele);
        // System.out.print("The element is find in first and last time at index is : "+FirstIndex +" or ");
        // int SecondIndex = findLastIndex(arr,ele);
        // System.out.print(SecondIndex);


    }
    // public static int findFirstIndex(int[] arr,int ele) {
    //     for(int i = 0;i<arr.length;i++){
            
    //         if(ele == arr[i]){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }
    // public static int findLastIndex(int[]arr,int ele) {
    //     for(int i = arr.length -1;i>=0;i--){
           
    //        if(ele == arr[i]){
    //         return i;
    //        }

    //     }
    //     return -1;
    // }
}


        
        
        
    
    

