import java.util.*;
public class FirstAndLastIdxBySingleLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter element : ");
        int ele = sc.nextInt();
        int[] arr = {1,2,3,4,2,5,2,6,7,2,7};
        // int[] ans = findFirstAndLastIndex(arr,ele);
        // System.out.println(("first index is : "+ans[0]+" last index is : "+ans[1]));
        int Fi = -1;
        int Li = -1;
        boolean flag = true;
        for(int i = 0;i<arr.length;i++){
            if(flag == true && ele == arr[i]){
            
                Fi=i;
                Li=i;
                flag = false; 
            }else if(ele == arr[i]){
                Li = i;
            }
            
        }
        // int[] ans = {Fi,Li};
        System.out.println("first index is : "+Fi+"\nlast index is : "+Li);
        
        
    }
    // public static int[] findFirstAndLastIndex(int[] arr,int ele){
    //     int Fi = -1;
    //     int Li = -1;
    //     boolean flag = true;
    //     for(int i = 0;i<arr.length;i++){
    //         if(flag == true && ele == arr[i]){
            
    //             Fi=i;
    //             Li=i;
    //             flag = false; 
    //         }else if(ele == arr[i]){
    //             Li = i;
    //         }
            
    //     }
        
    //     int[] ans = {Fi,Li};
    //     return ans;

        
    // }
    
}
