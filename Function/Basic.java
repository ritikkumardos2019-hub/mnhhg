

public class Basic {
    public static void main(String[] args) {
        // greet();
        int ans = sum(5,5);
        System.out.println(ans);
        
    }
    // public static void greet(){  // void = null -> matlab kuch return nhi karega
    //     System.out.println("Hello! Ritik");
    // }
    public static int sum(int a , int b){  // yahan par int hai isliye value return karega
        int sum = a + b;
        return sum;
    }
    
}
