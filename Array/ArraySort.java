import java.util.*;

public class ArraySort {
    public static void main(String[] args) {
        int[] arr = {5,3,2,7,1,4,6};
        // Arrays.sort(arr);
        // for(int i = 0;i<arr.length;i++){
        //     System.out.print(arr[i]+" ");
        // }
        int[] ans = Sort(arr);
        System.out.println(Arrays.toString(ans));

    }
    public static int[] Sort(int[]arr) {
        Arrays.sort(arr); 
        for(int i = 0;i<arr.length;i++){
            return arr;
        }
        return arr;

        
    }
    
}
