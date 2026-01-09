import java.util.*;
public class Concatenation {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4};
        int[] arr2 = {5,6,7,8};
        int l1 = arr1.length;
        int l2 = arr2.length;
        int concatlength = l1 + l2;
        int[] concatenate = new int[concatlength];
        for(int i = 0;i<concatlength;i++){
            
            int ele = 0;
            if(i<l1){
                ele = arr1[i];
            }else{
                ele = arr2[i-l1];
            }
            concatenate[i] = ele;
            System.out.print((concatenate[i]+" "));
        }
    }    
}        

        


    
    

