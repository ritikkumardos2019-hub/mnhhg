import java.util.*;
public class OccurenceOfSpecificCharacter {
    public static void main(String[] args) {
        //  Write a Java program to find the occurrence of a specific character in a string.
        String str = "we are watching television";
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);
        int ans = findOccurenceOfCharacter(str, ch);
        System.out.println("occurence is :"+ans);
    }
    public static int findOccurenceOfCharacter(String str,char ch){
        int count = 0;
        for(int i = 0;i<str.length();i++){
            char l = str.charAt(i);
            if(l == ch){
                count++;
            }
        }
        return count;
    }
    
}
