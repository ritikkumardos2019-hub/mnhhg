
import java.util.*;
public class VowelsInSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter sentence :");
        String sen = sc.nextLine();
        int count = 0;
        int i = 0;
        while(i < sen.length()){
            char ch = sen.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='o'||ch=='U'){
                count++ ;
            }
            i++;
        }
        System.out.println("vowels in sentence is :"+count);
    }
    
}
