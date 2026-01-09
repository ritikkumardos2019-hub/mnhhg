public class SecondMax {
    public static void main(String[] args) {
        int[] arr = {2,3,1,5,4,6,88,7,9};
        // int Max = Integer.MIN_VALUE;
        // for(int i = 0;i<arr.length;i++){
        //     if(arr[i] > Max){
        //         Max = arr[i];
        //     }
        // }
        
        // int Smax = Integer.MIN_VALUE;
        // for(int i = 0;i<arr.length;i++){
        //     if(arr[i] > Smax && arr[i] != Max){
        //         Smax = arr[i];
        //     }
        // }
        // System.out.println(Smax);
        // int firstMax = findMax(arr);
        // System.out.print("First and Second max is : "+firstMax+"  or ");
        int secondMax = findSecondMax(arr);
        System.out.println(secondMax);
    }
    public static int findMax(int[] arr){
        int Max = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] > Max){
                Max = arr[i];
            }
        }
        return Max;
        
    }    
    public static int findSecondMax(int[] arr){
        int Max = findMax(arr); 
        int Smax = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] > Smax && arr[i] != Max){
                Smax =arr[i];
            }
        }
        return Smax;
    }
}    
    
    
 
