import java.util.*;
public class SumOfDigitOfTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {17,5,3,4,7};
        int[] arr2 = {5,6,7,8,3};
        int l1 = arr1.length;
        int l2 = arr2.length;
        
        int reslength =l1 > l2 ?l1 : l2 ;
        int[] res = new int[reslength];
        int p1 = l1-1;
        int p2 = l2-1;
        int p3 = reslength -1;
        int carry = 0;
        while(p3 >= 0){
            int ele1 = p1 >= 0 ? arr1[p1] : 0;
            int ele2 = p2 >= 0 ? arr2[p2] : 0;
            int sum = ele1 + ele2 + carry;
            int digit = sum % 10;
            carry = sum / 10;
            res[p3] = digit;
            p1--;
            p2--;
            p3--;
        }
        if(carry > 0){
            int[] res2 = new int[reslength + 1];
            res2[0] = carry;
            for(int i = 0; i < reslength;i++){
                res2[i+1] = res[i];
            }
             res = res2;
        }
        System.out.println(Arrays.toString(res));

    }
    
}
