import java.util.*;
public class dandC_practice {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print(count(arr));
    }

    public static int count(int[]arr ){
        
        int majoritycount = arr.length/2;
        for(int i=0; i<arr.length; i++){
            int count =1;
            for(int j=i+1; j<arr.length; j++){
                
                if(arr[j]==arr[i]){
                    count++;
                }
            }
            // if(count> c){
            //     c = count;
            // }
            if(count >majoritycount){
                return arr[i];
            }
            
        }
        
        return -1;
    }
}
