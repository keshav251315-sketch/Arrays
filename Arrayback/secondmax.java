import java.util.Scanner;

public class secondmax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = sc.nextInt();
        // System.out.println("Enter no. to find : ");
        // int a = sc.nextInt();
        int [] arr = new int [n];
        System.out.println("Enter the elements : ");
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        int secmax = arr[0];
        for (int i=0; i<n-1; i++){
            if (arr[i]<arr[i+1]){
                max = arr[i+1];
            }
        }
        for (int i=0; i<n-1; i++){
            if (arr[i]<arr[i+1] && arr[i+1]<max){
                secmax = arr[i+1];
            }
        }
        System.out.println(secmax);
    }
    
}
