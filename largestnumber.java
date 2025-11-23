import java.util.*;
import java.util.Scanner;
public class largestnumber {
    public static int largest(int arr[]){
    
    int largerst = Integer.MIN_VALUE;
    for( int i=0; i<arr.length;i++){
        if(largerst < arr[i]){
            largerst = arr[i];
        }

    }
   
    return largerst;
  }
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter no. of Elements");
    int n = sc.nextInt();
    System.out.println("enter Elements");
    int arr[]= new int[n];
    for( int i=0; i<n; i++){
        arr[i] = sc.nextInt();
    }
   System.out.println("largest no. is = "+ largest(arr));
  }
}