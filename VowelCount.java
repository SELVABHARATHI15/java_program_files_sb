import java.util.*;
public class VowelCount{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String str1 = sc.next();
        char st ;
        int count = 0;
        String st1 ="";
        for (int i=0;i<str1.length();i++){
            st = str1.charAt(i);
            if (st == 'a'||st == 'e'||st == 'i'||st == 'o'||st == 'u'){
                st1 =st1+" "+st;
                count+=1;
            }
        }
        System.out.println("String Input: "+str1+"\n Vowel Output: "+st1);
        System.out.println("Count Of Vowel :"+count);
    }
}