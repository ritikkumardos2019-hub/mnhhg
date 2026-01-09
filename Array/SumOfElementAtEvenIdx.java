public class SumOfElementAtEvenIdx {
    public static void main(String[] args) {
        // sum of element at even index
        int[] arr = {10,4,6,7,8,9,3,2,5};
        // int sum = 0;
        // for(int i = 0;i<arr.length;i+=1){
        //     if(i % 2 == 0){
        //         sum = sum + arr[i];
        //     }
        // }
        //System.out.println("Total sum of given array at even index is : "+sum);
        int ans = SumOfEle(arr);
        System.out.println("Total sum of given array at even index is : "+ans);

    }
    public static int SumOfEle(int[] arr) {
        int sum = 0;
        for(int i = 0;i<arr.length;i+=1){
            if(i % 2 == 0){
                sum = sum + arr[i];
            }
        }
        return sum;
    }
    
}
