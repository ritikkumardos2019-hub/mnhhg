import java.util.*;
public class MaxAndMinEleBySingleLoop {
    public static void main(String[] args) {
        //find maximum and minimum element using single loop and 
        //then find difference betweeen them
        int[] arr = {1,5,3,6,9,2};
        // int Max = Integer.MIN_VALUE;
        // int Min = Integer.MAX_VALUE;
        // int diff = 0;
        // for(int i = 0; i<arr.length;i++){
        //     if(arr[i] > Max){
        //         Max = arr[i];
        //     }
        //     if(arr[i] < Min){
        //         Min = arr[i];
        //     }
        //}
        // diff = Max - Min;
        // System.out.println("Max element is : "+Max+" \nMin element is : "+Min);
        // // System.out.println("difference of Largest and smallest element in array is : "+diff);
        int[] ans = findMaxAndMin(arr);
        System.out.println("Maximum element is : "+ans[0]+"\nMinimum element is : "+ans[1]+"\nDifference is : "+ans[2]);
        
        
    }
    public static int[] findMaxAndMin(int[] arr){
        int diff = 0;
        int Max = Integer.MIN_VALUE;
        int Min = Integer.MAX_VALUE;
        for(int i = 0; i<arr.length;i++){
            if(Max < arr[i]){
                Max = arr[i];

            }
            if(Min > arr[i]){
                Min = arr[i];
            }
        }
        
        diff = Max - Min;
        int[] ans = {Max,Min,diff};
        return ans;


    }
    
}
