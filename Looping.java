import java.util.*;
public class Looping {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number :");
        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            System.out.print(i+" ");
        }
        System.out.println();
        do{
            System.out.print(n+" ");
            --n;
        }while(n!=0);
    }
}
