import java.util.*;
public class arraysubarray {
    public static void subarray(int arr[]){
        int currSum=0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                currSum=0;
                for(int k=i; k<=j; k++){
                    //System.out.print(arr[k]+" ");
                    currSum += arr[k];
                }
                

                System.out.println(currSum);
                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }
            System.out.println();
            
        }
        System.out.println("max Sum= "+ maxSum);
       
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of elements");
        int n = sc.nextInt();
        System.out.println("Enter elements");
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        subarray(arr);

    }
}
