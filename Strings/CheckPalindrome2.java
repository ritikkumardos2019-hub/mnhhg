import java.util.*;

public class CheckPalindrome2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");

        String str = sc.nextLine();
        boolean rev = checkpalindrome(str);
        System.out.println(rev);

    }
    public static boolean checkpalindrome(String str){
        if(str.length()==0 || str.length()==1){
            return true;
        }
        // String ans = "";
        str = toLowercase(str);
        int start = 0;
        int end = str.length()-1;
        for(int i = 0;i<str.length();i++){
            char first = str.charAt(start);
            char last = str.charAt(end);
            if(first != last){
                return false;
            }
            start++;
            end--;
                
        }
        return true;
    }
    public static String toLowercase(String str){
        if(str.length()==0){
            return str;
        }
        String ans = "";
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch>='A' && ch<='Z'){
                // ch = (char)(ch-'A'+'a');
                ch = (char)(ch+32);
            }
            ans = ans + ch;

        }
        return ans;
    }
}
