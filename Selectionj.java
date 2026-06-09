
import java.util.Arrays;

class Selectionj{
    public static void main(String[] args) {
        int arr[] = {5,2,7,1,9,4,8,3,6};
        for(int i=0;i<arr.length-1;i++){
            int minind = i;
            for (int j = i+1;j<arr.length;j++){
                if(arr[j]<arr[minind]){
                    minind =j;
                }
            }
            int temp =arr[minind];
            arr[minind] = arr[i];
            arr[i] = temp;
        }
        System.out.println("Sorted array: ");
        System.out.println(Arrays.toString(arr));
    }
}