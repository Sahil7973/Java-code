import java.util.Scanner;

public class condition {
    public static void main(String args[]){
        System.out.println("Enter the income");
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();

        if(income < 500000){
            System.out.println ("0% tax");
        }
        else if(income >500000 || income < 1000000){
            System.out.println("18% tax");
            System.out.println("total tax on income is" + (int)(income * 0.18));
        }
        else{
            System.out.println("30% tax");
            System.out.println("total tax on income is" + (int)(income * 0.30));
        }
    }
    
}
