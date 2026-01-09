public class ProductOfElementAtOddIDX {
    public static void main(String[] args) {
        // Product of element at odd index
        int[] arr = {2,3,6,5,4,2,7,8,9,1,0};
        // int product = 1;
        // for(int i = 0;i<arr.length;i++){
        //     if(i % 2 != 0){
        //         product = product * arr[i];
        //     }
        // }
        //System.out.println("Product of element in given array at odd index is : "+product);
        int ans = ProductOfEle(arr);
        System.out.println("Product of element in given array at odd index is : "+ans);
    }
    public static int ProductOfEle(int[] arr) {
        int product = 1;
        for(int i = 0;i<arr.length;i++){
            if(i % 2 != 0){
                product = product * arr[i];
            }
        }
        return product;
        
    }
    
}
