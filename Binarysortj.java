import java.util.*;
class Binarysortj{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] ={1,2,3,4,5,6,7,8,9,12};
        int low = 0;
        boolean f = false;
        int high = arr.length-1;
        System.out.println("Enter the n: ");
        int n = sc.nextInt();
        int mid = 0;
        while(low<=high){
            mid = (low+high)/2;
            if(arr[mid] == n){
                System.out.println("Found : "+n+"\nindex : "+mid);
                f = true;
                break;
            }
            else if(n>arr[mid]){
                low = mid +1;
            }
            else{
                high = mid -1;
            }
        }
        if(!f){
            System.out.println("not found");
        }
        // System.out.println(Arrays.toString(arr));

    }
}