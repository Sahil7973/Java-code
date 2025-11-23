import java.util.*;
import java.util.Scanner;

public class linearsearch {
    public static int linear(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of elements");
        int n = sc.nextInt();
        System.out.println("enter elements");
        int arr[] = new int[n];

        for(int i=0 ; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("enter the value to be searched or key = ");
       
        int key = sc.nextInt();
        
        for( int i=0; i<n; i++){
            if(key == arr[i]){
                System.out.println("index no. of key = "+ i);
                return i;
            }
            else{
                System.out.print("Key not found");
                return -1;
            }
            
        }
        return -1;
    }
    
    public static void main(String args[]){
        linear();
    }
}
