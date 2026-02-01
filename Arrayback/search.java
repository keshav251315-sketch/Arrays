
import java.util.Scanner;



public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = sc.nextInt();
        System.out.println("Enter no. to find : ");
        int a = sc.nextInt();
        int [] arr = new int [n];
        System.out.println("Enter the elements : ");
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int flag = 1;
        for (int i=0; i<n; i++){
           if (arr[i]!=a){
                flag = 0;
           }
           else {
                flag = 1;
                break;
           }
        }
        if (flag==1)   { 
        System.out.println("Found!!");
        }
        else {
        System.out.println("Not Found!!");
        }

    }
}
