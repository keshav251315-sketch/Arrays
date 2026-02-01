
import java.util.Scanner;

public class TWOSUM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = sc.nextInt();
        int [] arr = new int [n];
        int []brr = new int [2];
        int target = 5;
        System.out.println("Enter the elements of the array : ");
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for (int i=0; i<n; i++){
            for (int j=i+1; j<n; j++){
                if (arr[i] + arr[j] == target){
                    brr[0] = i;
                    brr[1] = j;  
                    break;
                }
            }
        }
        System.out.println("Elements are : ");
        for (int i=0; i<2; i++){
            System.out.println(brr[i]);
        }

    }
}
