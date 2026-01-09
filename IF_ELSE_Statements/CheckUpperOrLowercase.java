import java.util.*;
public class CheckUpperOrLowercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character : ");
        char ch = sc.next().charAt(0);
        int asciival = (int)ch;
        if(asciival >= 65 && asciival <= 90){
            System.out.println("it is a uppercase");
        }else if(asciival >= 97 && asciival <= 122){
            System.out.println("it is lowercase");
        }else{
            System.out.println("not a character");
        }
    }
    
}
