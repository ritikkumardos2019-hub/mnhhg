import java.util.*;
public class UppercaseToLowercase {
    public static void main(String[] args) {
        String str = "we are playing cricket";
        str = tolowercase(str);
        

        
    }
    public static String tolowercase(String str){
        String ans = "";
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                ch = (char)(ch+32);
            }
            ans+=ch;
        }
        return ans;
        
    }
    
}
