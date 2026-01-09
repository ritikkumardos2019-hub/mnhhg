import java.util.*;
public class ArrayReverse {
    public static void main(String[] args) {
        int[]arr = {1,4,8,3,9,2};
        // int[]res = new int[arr.length];
        // for(int i = arr.length - 1;i>=0;i--){
        //     res[arr.length-1-i] = arr[i];
        // }
        // for(int i = 0;i<arr.length;i++){
        //     System.out.print(res[i]+" "); 
        // }
        // int[] ans = Reverse(arr);
        // System.out.println(Arrays.toString(ans));
        ReverseSelf(arr);
        System.out.println(Arrays.toString(arr));

    }  //solve reverse array by using function
    // public static int[] Reverse(int[] arr) {
    //     int[] res = new int[arr.length];
    //     for(int i = arr.length-1;i>=0;i--){
    //         res[arr.length-1-i] = arr[i];
    //     }
    //     return res;    

        
        
    // }  // by using while loop and  using swap
    public static void ReverseSelf(int[] arr){
        
        int st = 0;
        int end = arr.length - 1;
        while(st<end){
            int k = arr[st];
            arr[st] = arr[end];
            arr[end] = k;
            st++;
            end--;
        }
        
        
    }
    
}
