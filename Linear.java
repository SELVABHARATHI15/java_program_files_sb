import java.util.*;
class Linear{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[] arr = new int[]{1,2,3,4,5,6,7,8,8,45,32,233,43};
        Boolean f = false;
        System.out.printf("Enter the n values: ");
        int n = sc.nextInt();
        int c = 0;
        for (int i:arr){
            if (i==n){
                f =true;
                break;
            }
            c+=1;
        }
        if(f==true){
            System.out.println("Found: "+arr[c]+"\nindex : "+c);
        }
        else{
            System.out.println("not Found:"+arr);
        }

    }
}