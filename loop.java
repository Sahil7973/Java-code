import java.util.Scanner;

public class loop {
    public static void main(String args[]){
        int sum=0, i=0;
         System.out.println("enter number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       
        // while(  i <= n){
        //     sum = sum+i;
        //     i++;
        // }

        for(i=0; i<=n; i++){
            sum += i;
        }
        System.out.println(sum);
    }
    
}
