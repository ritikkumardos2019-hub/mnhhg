public class Minimum {
    public static void main(String[] args) {
        int[] arr = {-5,-3,99,-99,-101};
        // int min = Integer.MAX_VALUE;
        // for(int i = 0;i<arr.length;i++){
        //     if(arr[i]<min){
        //         min = arr[i];
        //     }
        // }
        // System.out.print(min);
        int ans = Min(arr);
        System.out.println(ans);
        
    
    }
    public static int Min(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
    
}
