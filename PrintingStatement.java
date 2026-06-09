import java.util.*;

public class PrintingStatement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Java programming language started!");
        String line = "__________________________________________";
        System.out.println(line);
        System.out.println("Input via the Scanner class (or) library");
        System.out.println(line);
        System.out.print("Number 1:");
        int n1 = sc.nextInt();
        System.out.print("Number 2:");
        float n2 = sc.nextFloat();
        System.out.print("String :");
        String s = sc.next();
        System.out.println(line);
        System.out.println("Addition:"+(n1+n2));
        System.out.println("print string:"+s);
    }

}
