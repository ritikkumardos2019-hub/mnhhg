import java.util.*;
public class LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String str = sc.nextLine();
        findLongestWordAndLength(str);
        
    }
    public static void findLongestWordAndLength(String str){
        if(str.length()==0){
            return;
        }
        int count = 0;
        int max = 0;
        String countstr = " ";
        String maxstr = " ";
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch != ' '){
                countstr += ch;
                count++;
            }else{
                if(max < count){ //(agar hum yahan par (max <= count) likhenge to last wala bada print hoga)
                    max = count;
                    maxstr = countstr;
                }
                count = 0;
                countstr = "";
            }

        }
        if(max < count){
            max = count;
            maxstr = countstr;
        }
        System.out.println(max+"\n"+maxstr);
    }
    
}
