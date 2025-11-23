import java.util.*;
public class arraypairs {
    public static int pairs(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1; j<arr.length; j++){
                System.out.print("("+ arr[i]+","+arr[j] +")");
            }
            System.out.println();
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of Elements");
        int n = sc.nextInt();
        System.out.println("Enter numbers");
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        System.out.println(pairs(arr));

    }
}
