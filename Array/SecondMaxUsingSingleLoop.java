import java.util.*;
public class SecondMaxUsingSingleLoop {
    
    public static void main(String[] args) {
        int[] arr = {1,4,2,3,55,6,8,77,45,8};
        // int max = Integer.MIN_VALUE;
        // int smax = Integer.MIN_VALUE;
        // for(int i = 0;i<arr.length;i++){
        //     int ele = arr[i];
        //     if(max < ele){
        //         smax = max;
        //         max = ele;
        //     }else if(smax < ele){
        //         smax = ele;

        //     }

        // }
        // System.out.println(smax);
        int ans = findSmax(arr);
        System.out.print(ans);
    }
    public static int findSmax(int[] arr){
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            int ele = arr[i];
            if(max < ele){
                smax = max;
                max = ele;
            }else if(smax < ele){
                smax = ele;

            }
        }
        return smax;
    }
}
