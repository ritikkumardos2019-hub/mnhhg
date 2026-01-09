import java.util.*;
public class RemoveDuplicateEleInSortedArray {
    public static void main(String[] args) {
        int[] arr = {1,2,7,7,2,3,4,4,4,5,5,5};
        int[] res = new int[arr.length];
        res[0] = arr[0];
        int idx = 1;
        for(int i = 1;i<arr.length;i++){
            int curr = arr[i];
            int pre = arr[i-1];
            if(pre != curr){
                res[idx] = curr;
                idx++;
            }
            
        }
        System.out.println(Arrays.toString(res));
        
        // int[] ans = RemoveDuplicate(arr);
        // System.out.println(Arrays.toString(ans));

    }
    // public static int[] RemoveDuplicate(int[] arr){
    //     int[] res = new int[arr.length];
    //     res[0] = arr[0];
    //     int idx = 1;
    //     for(int i = 1;i<arr.length;i++){
    //         int curr = arr[i];
    //         int pre = arr[i-1];
    //         if(pre != curr){
    //             res[idx] = curr;
    //             idx++;
    //         }
    //     }
    //     return res;
    // }
}    

