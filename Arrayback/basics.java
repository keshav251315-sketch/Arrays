
import java.util.Scanner;







public class basics {
    public static void main (String[] args){
        // int [] arr = {5,-8,2,7,46};
        // for (int i=0; i<arr.length; i++)
        // {

        // System.out.println(arr[i] + " ");

        // }
        Scanner sc = new Scanner(System.in);


        int [] arr = new int[7];
        
        // for(int i=0; i<7; i++){
        //     System.out.println(arr[i] + " ");
        // }

        for (int i=0; i<7; i++){
            arr[i] = sc.nextInt();
        }

        for (int i=0; i<7; i++){
            System.out.println(arr[i]*2+" ");
        }
        
        
    }
}
