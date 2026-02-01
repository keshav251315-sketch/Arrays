
import java.util.Scanner;



public class firstques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
           int n = sc.nextInt();
           int [] arr = new int[n];

           for (int i=0; i<n; i++){
                arr[i] = sc.nextInt();
           }

           for(int i=0; i<n; i++){
                if (arr[i]<0)
                {
                    System.out.print(arr[i] + " ");
                }
                else {
                    System.out.println("No negetive elemnts: ");
                    break;
                }
                
           }

    }
}
