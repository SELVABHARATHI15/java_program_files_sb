import java.util.*;
public class Mathsj {
  static int myMethod(int a,int b) {
    return a+b;
  }

  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int x = sc.nextInt();
  int y = sc.nextInt();
    System.out.println("add "+myMethod(x,y));
  }
}
