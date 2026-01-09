import java.util.*;
public class VowelsInSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter sentence :");
        String sentence = sc.nextLine();
        int count = 0;
        for(int i = 0 ; i < sentence.length(); i++){
            char ch = sentence.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='o'||ch=='U'){
                count++ ;
            }
        }
        System.out.println("vowel in sentence is :" +count);
        
    }
    
}
