import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter string :");
        String str = sc.nextLine();
        String rev = "";
        int i = str.length() - 1;
        while(i >= 0){
            char ch = str.charAt(i);
            rev = rev +ch;
            i--;
        }
        System.out.print(rev);
    }
    
}
