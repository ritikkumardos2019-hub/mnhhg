public class Maximum {
    public static void main(String[] args) {
        int[] arr = {-2,4,32,1,78,-55,434,23};
        // int max = Integer.MIN_VALUE;
        // for(int i = 0;i<arr.length;i++){
        //     if(arr[i]>max){
        //         max = arr[i];
        //     }
            
        // }    
        // System.out.println(max);
        int ans = Max(arr);
        System.out.println((ans));
    }
    public static int Max(int[] arr) {
        int Max = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] > Max){
                Max = arr[i];
            }
        }
        return Max;
        
    }
    
}
