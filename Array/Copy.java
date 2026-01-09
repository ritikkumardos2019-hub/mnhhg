import java.util.*;
public class Copy{
    public static void main(String[] args) {
        int[] arr = {4,6,2,4,1,7,3};
        int[] arr_copy = new int[arr.length];
        for(int i = 0;i<arr.length;i++){ //copying
            arr_copy[i] = arr[i];
            // System.out.print(arr_copy[i]+" ");
        }
        
        // for(int i = 0;i<arr_copy.length;i++){ //printing
        //     System.out.print(arr_copy[i]+" ");
        // }
        int[] ans = MakeCopy(arr);
        System.out.println(Arrays.toString(ans));
    }
    public static int[] MakeCopy(int[] arr){
        int[] arr_copy = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            arr_copy[i] = arr[i];
        }
        return arr_copy;
    }
}
