public class CommonElements {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {2,3,1,4,7};
        int l1 = arr1.length;
        int l2 = arr2.length;
        for(int i = 0;i<l1;i++){
            int ele1 = arr1[i];
            for(int j = 0; j<l2;j++){
                int ele2 = arr2[j];
                if(ele1 == ele2){
                    System.out.print(arr2[j]+" ");
                }
            }
        }
    }    
}        
    
    

