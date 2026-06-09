import java.util.*;
public class Reverse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string vlaue: ");
        String str1 = sc.next();
        String rev = "";
        for(int i=0 ;i<str1.length() ;i++){
            rev = str1.charAt(i) + rev;
        }
        System.out.println("Reverse value :"+rev);
    }
}