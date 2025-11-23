import java.util.Scanner;

public class reverse_num {
    /**
     * 
     */
    public static void main(String args[]){
        int dig=0;
        System.out.println("enter your number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n>0){
             dig = n%10;
              System.out.print(dig);
            n = n/10;
             
        }
       System.out.println();
    }
}
