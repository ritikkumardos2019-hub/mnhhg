import java.util.*;
public class FirstIndex {
    public static void main(String[] args) {
        int[] arr = {4,2,1,7,0,3,9,7,2};
        Scanner sc = new Scanner(System.in);
        System.out.print("enter element : ");
        int ele = sc.nextInt();
        int ans = FirstIndex(arr,ele);
        System.out.println("The element is find in first time at index : "+ans);
    }
    public static int FirstIndex(int[] arr,int ele){
        for(int i = 0;i<arr.length;i++){
            
            if(ele == arr[i]){
                return i;
            }
            
        }
        return -1;
    }
    
}
