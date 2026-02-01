
import java.util.Scanner;



public class ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array :) ");
            int n = sc.nextInt();
            int[] arr = new int [n];
        System.out.println("Enter the elements of the array : ");
            for (int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            for (int i=0; i<n; i++){
              if (arr[i]%2==0){
                arr[i] += 10;
              }
              else {
                arr[i] *= 2;
              }
            }
             for (int i=0; i<n; i++){
                System.out.print(arr[i] + " ");
            }
            
    }
}
