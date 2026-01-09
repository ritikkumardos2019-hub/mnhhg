import java.util.*;
public class MergeTwoSorted {
    public static void main(String[] args) {
        int[] arr1 = {2,2,3,4,5,8};
        int[] arr2 = {1,2,4,4,6};
        int l1 = arr1.length;
        int l2 = arr2.length; 
        int mergelength = l1 + l2;
        int[] merge = new int[mergelength];
        int p1 = 0;
        int p2 = 0;
        int p3 = 0;

        while(p3 < merge.length){
            int ele1 = p1 < l1 ? arr1[p1] : Integer.MAX_VALUE; //true : false
            int ele2 = p2 < l2 ? arr2[p2] : Integer.MAX_VALUE;

            if(ele1 < ele2){
                merge[p3] = ele1;
                p1++; 
            }else{ //(ele2 <= ele1)
                merge[p3] = ele2;
                p2++;
            }
            p3++;
        }
        System.out.println(Arrays.toString(merge));
            
            
        
    }
    
}
