public class SecondMin {
    public static void main(String[] args) {
        int[] arr = {-2,-3,-5,-55,4,88,-77};
        // int Min = Integer.MAX_VALUE;
        // for(int i = 0; i < arr.length;i++){
        //     if(arr[i] < Min){
        //         Min = arr[i];
        //     }
        // }
        
        // int Smin = Integer.MAX_VALUE;
        // for(int i = 0;i < arr.length;i++){
        //     if(arr[i] < Smin && arr[i] != Min){
        //         Smin = arr[i];
        //     }
        // }
        // System.out.println(Smin);
        // int firstMin = findMin(arr);
        // System.out.print("First and Second Min is : "+firstMin+" or ");
        int secondMin = findSecondMin(arr);
        System.out.println(secondMin);
    }
    public static int findMin(int[] arr){
        int Min = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length;i++){
            if(arr[i] < Min){
                Min = arr[i];
            }
        }
        return Min;
    }
    public static int findSecondMin(int[] arr){
        int Min = findMin(arr);
        int Smin = Integer.MAX_VALUE;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < Smin && arr[i] != Min){
                Smin = arr[i];
            }
        }
        return Smin;
    }
    
}
