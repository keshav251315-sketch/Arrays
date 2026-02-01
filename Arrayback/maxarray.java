
import java.util.Scanner;



public class maxarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            // int n = sc.nextInt();
            // int [] arr = new int[n];
            // int max = arr[0];

            // for (int i=0; i<n; i++){
            //     arr[i] = sc.nextInt();
            // }
            // for (int i=0; i<n-1; i++){
            //     if (arr[i]<arr[i+1]){
            //         max = arr[i+1];
            //     }
            // }
            // System.out.println(max);
            int n = sc.nextInt();
            int [] arr = new int[n];
            int min = Integer.MAX_VALUE;

            for (int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            for (int i=0; i<n-1; i++){
                if (arr[i]>arr[i+1]){
                    min = arr[i+1];
                }
            }
            System.out.println(min);
    }

}
