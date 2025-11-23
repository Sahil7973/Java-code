import java.util.Scanner;

public class binarysearch {
    public static int binary(int arr[], int key){
        int start= 0, end = arr.length-1;
        while(start<=end){
            int mid = (start+end)/2;

            if(arr[mid]==key){//found
                return mid;
            }
            if(arr[mid]<key){//right
                start = mid+1;
            }
            else{//left
                end= mid-1;
        }
    }
    return -1;
}
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the no. of elements");
        int n = sc.nextInt();
        int arr[]= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println("Enter key");
        int key= sc.nextInt();
        System.out.println("inidex of key = "+ binary(arr, key));
        
    }
}
