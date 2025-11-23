import java.util.*;
public class  binomial {
    public static int binomial(int n, int r){
    
    int ans=n-r;
    int fact1=fact(ans);
    int fact2=fact(n);
   // System.out.println(fact);
   return fact2/(r*fact1);
}
public static int fact(int n){
    if(n==1 ||n==0){
        return n;
    }
    return n*fact(n-1);
}
public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    System.out.println(binomial(n,m));
}
}
