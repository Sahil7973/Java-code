public class insertionsort {
    public static void insertion(int arr[]){
     
        for(int i=0; i<arr.length; i++){
            int curr = arr[i];
            int j= i-1;
            while(j>=0 && arr[j]>curr){
                arr[j+1]= arr[j];
                j--;
            }
            arr[j+1]=curr;
            
        }
        
    }
    public static void sorted(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {8,2,1,5,4};
        insertion(arr);
        sorted(arr);
        
        }
    }
    

