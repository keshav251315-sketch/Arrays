
import java.util.Scanner;



public class arraysum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size :) ");
            int n = sc.nextInt();
                int product = 1;
            int [] arr = new int[n];
            System.out.println("Enter elemments of the array : )");
            for (int i=0; i<n; i++){
                arr[i] = sc.nextInt();

            }
            for (int i=0; i<n; i++){
               
                product *= arr[i];

            }

            System.out.println(product);


    }
}
