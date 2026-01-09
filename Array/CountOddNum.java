public class CountOddNum {
    public static void main(String[] args) {
        int[] arr = {1,3,2,4,5,6,7,8,9,13};
        // int count = 0;
        // for(int i = 0; i < arr.length;i++){
        //     if(arr[i] % 2 != 0){
        //         count++;
        //     }
        // }
        //System.out.println("Total Odd element in given array is : "+count);
        int ans = findOddNum(arr);
        System.out.println("Total Odd element in given array is : "+ans);

    }
    public static int findOddNum(int[] arr) {
        int count = 0;
        for(int i = 0; i < arr.length;i++){
            if(arr[i] % 2 != 0){
                count++;
            }
        }
        return count;
    }
    
}
