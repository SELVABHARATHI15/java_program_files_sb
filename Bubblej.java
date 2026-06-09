import java.util.Arrays;
class Bubblej{
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        int[] arr = {3,1,8,5,2};
        for(int i = 0;i < arr.length-1;i++){
            for(int j = 0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp =arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println("Sorted array: ");
        System.out.println(Arrays.toString(arr));
    }
}