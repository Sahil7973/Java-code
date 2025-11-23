import java.util.Scanner;

public class arrayPrefixSum {
//     public static void prefixSum(int arr[]){
//         int currSum=0;
//         int maxSum = Integer.MIN_VALUE;

//         int prefix[]= new int[arr.length];
//         prefix[0]= arr[0];
//         for(int i=1;i<=prefix.length; i++){
//             prefix[i] = prefix[i-1] + arr[i];
//         }

//         for(int i=0; i<=arr.length; i++){
//             for(int j=i; j<arr.length; j++){
//                 currSum=0;
//                 currSum = i==0 ? prefix[j] : prefix[j]- prefix[i-1];
//                 if(maxSum<currSum){
//                     maxSum = currSum;
//                 }
                
//                 }
//             }
//             System.out.print(maxSum);
//     }
    
    public static int KADANES(int arr[]){
        int currSum=0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            currSum += arr[i];
            if(currSum<0){
                currSum=0;
            }
            maxSum = Math.max(maxSum, currSum);
        }
        System.out.print("max sum = "+maxSum);
        return -1;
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
        KADANES(arr);
    }
}    

