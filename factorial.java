import java.util.*;
public class factorial{

    public static int fact_no(int n){
        int fact = 1;
        if(n==0){
           fact = 1;
        }
        for(int i=n; i>0;i--){
            fact *= i;
        }
        return fact;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int factorial_no = fact_no(n);
        System.out.println(factorial_no);
    }
}