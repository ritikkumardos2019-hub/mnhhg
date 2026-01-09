import java.util.*;
public class CheckAscendingOrder {
    public static void main(String[] args) {
        int[] arr = {1,2,2,3,4,5,6,6,6,7};
        
        boolean res = check(arr);
        System.out.println(res);
    }
    public static boolean check(int[] arr){
        for(int i = 1;i<arr.length;i++){
            int curr = arr[i];
            int pre = arr[i-1];

            if(pre>curr){
                return false;
            }
        }
        return true;
    }
    
}
