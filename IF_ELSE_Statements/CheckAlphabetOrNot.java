import java.util.*;
public class CheckAlphabetOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character : ");
        char ch = sc.next().charAt(0);
        int asciival = (int)ch;
        if(asciival >= 65 && asciival <= 90){
            System.out.println("it is a alphabet");
        }else if(asciival >= 97 && asciival <= 122){
            System.out.println("it is a alphabet");
        }else{
            System.out.println("it is not a alphabet");
        }
        
    }
    
    
    
}
