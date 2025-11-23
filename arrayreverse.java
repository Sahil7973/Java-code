import java.util.*;
import java.util.Scanner;
public class arrayreverse {
    public static int arr_reverse(int arr[]){
        int start=0, end= arr.length-1, temp;
        while(start<end){
            temp = arr[start];
            arr[start]=arr[end];
            arr[end]= temp;
            start++;
            end--;
            }
            return 1; 
        }
        

    
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Total no. of elements ");
        int n= sc.nextInt();
        System.out.println("Enter  elements ");
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
             arr[i] = sc.nextInt();
        }
      arr_reverse(arr);
      for(int i=0;i<arr.length; i++){
        System.out.print(arr[i]+" ");
      }
    }
    
}
