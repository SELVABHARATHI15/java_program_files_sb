
import java.util.Scanner;

public class Datatype{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = 5;
        int y = 45;
        float myFloatNum = 5.99f;
        char myLetter = 'D';
        boolean myBool = true;
        String myText = "Hello";
        System.out.println("myNum "+(x+y));
        System.out.println("myFloatNum "+myFloatNum);
        System.out.println("myLetter "+myLetter);
        System.out.println("myText "+myText);
        System.out.println("myBool "+myBool);
        System.out.println("fdgdsfsd"+"dfdfsf"+"gffgfg");
        System.out.println(Byte.MIN_VALUE+" to "+Byte.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE+" to "+Integer.MAX_VALUE);
        System.out.println(Short.MIN_VALUE+" to "+Short.MAX_VALUE);
        System.out.println(Long.MIN_VALUE+" to "+Long.MAX_VALUE);
        System.out.println(Float.MIN_VALUE+" to "+Float.MAX_VALUE);
        System.out.println(Double.MIN_VALUE+" to "+Double.MAX_VALUE);   
        var xy = sc.next();
        System.out.println(xy.getClass().getSimpleName());
    }
}