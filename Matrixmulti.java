import java.util.*;
class Matrixmulti{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];
        int[][] b = new int[3][3];
        int[][] c = new int[3][3];
        System.out.println("Enter the A metrix:");
        for (int i=0;i<3;i++){
            for(int j =0;j<3;j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the B metrix:");
        for (int i=0;i<3;i++){
            for(int j =0;j<3;j++){
                b[i][j] = sc.nextInt();
            }
        }
        for (int i=0;i<3;i++){
            for(int j =0;j<3;j++){
                for(int k=0;k<3;k++){
                    c[i][j] = a[i][k] * b[k][j];
                }
            }
        }

        System.out.println("multiplication C = A x B:");
        for (int i=0;i<3;i++){
            for(int j =0;j<3;j++){
                System.out.print(c[i][j]+"\t");
            }
            System.out.println();
        }
    }
}