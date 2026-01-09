import java.util.*;
public class YoungestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Ram's age : ");
        int Ram = sc.nextInt();
        System.out.print("Enter Shyam's age : ");
        int Shyam = sc.nextInt();
        System.out.print("Enter Ajay's age : ");
        int Ajay = sc.nextInt();
        // if(Ram < Shyam && Ram < Ajay){
        //     System.out.println("Ram is youngest");
        // }else if(Shyam < Ram && Shyam < Ajay){
        //     System.out.println("Shyam is youngest");
        // }else{
        //     System.out.println("Ajay is youngest");
        // }
        if(Ram < Shyam){
            if(Ram < Ajay){
                System.out.println("Ram is youngest");
            }else{ //(Ajay < Ram)
                System.out.println("Ajay is youngest");
            }
        }else if(Shyam < Ram){
            if(Shyam <Ajay){
                System.out.println("Shyam is youngest");
            }else{ //(Ajay < Shyam)
                System.out.println("Ajay is youngest");
            }
        }else{
            System.out.println("Ajay is youngest");
        }
    }
    
}
