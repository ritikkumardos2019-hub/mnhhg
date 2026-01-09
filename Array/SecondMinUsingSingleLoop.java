import java.util.*;
public class SecondMinUsingSingleLoop{
    public static void main(String[] args) {
        int[] arr = {-3,-2,-8,-99,-66,5};
        // int min = Integer.MAX_VALUE;
        // int smin = Integer.MAX_VALUE;
        // for(int i = 0;i<arr.length;i++){
        //     int ele = arr[i];
        //     if(min > ele){
        //         smin = min;
        //         min = ele;
        //     }else if(smin > ele){
        //         smin = ele;
        //     }
        // }
        // System.out.println("Second minimum is : "+smin);
        int ans = findSmin(arr);
        System.out.print("second minimum is : "+ans);
    }
    public static int findSmin(int[] arr){
        int min = Integer.MAX_VALUE;
        int smin = Integer.MAX_VALUE;
        for(int i = 0;i<arr.length;i++){
            int ele = arr[i];
            if(min > ele){
                smin = min;
                min = ele;
            }else if(smin > ele){
                smin = ele;
            }
        }
        return smin;
    }
}