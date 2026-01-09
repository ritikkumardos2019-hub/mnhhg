public class CountEvenNum {
    public static void main(String[] args) {
        int[] arr = {1,3,4,2,6,7,8,12,14,2};
        // int count = 0;
        // for(int i = 0;i<arr.length;i++){
        //     if(arr[i] % 2 == 0){
        //         count++;
        //     }
        // }
        // System.out.println("Total Even element in given array is : "+count);
        int ans = findEvenNum(arr);
        System.out.println("Total Even element in given array is : "+ans);
    }
    public static int findEvenNum(int[] arr) {
        int count = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] % 2 == 0){
                count++;
            }
        }
        return count;
        
    }
    
}
