public class Basic {
    public static void main(String[] args) {
        int count = 0;
        for(int i = 1;i<=100;i++){
            if(i%2!=0 && i%3!=0){
                System.out.println(i);
                
                count++;
                
            }
        }
        System.out.println("total number which is not divisible by 2 and 3 is ="+count);
    }
    
}
