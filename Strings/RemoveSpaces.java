import java.util.*;
public class RemoveSpaces {
    public static void main(String[] args) {
        // Write a Java program to remove all the spaces from a string.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();
        String ans = RemoveSpace(str);
        System.out.println(ans);

    }
    public static String RemoveSpace(String str){
        String countstr = "";
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch != ' '){
                countstr = countstr + ch;
            }
        }
        return countstr;
    }
    
}
