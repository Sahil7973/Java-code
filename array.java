import java.util.*;

public class array {
    public static void update(int marks[]){
        for(int i=0; i<marks.length; i++){
            marks[i]=marks[i]+1;
        }
    }
    public static void main(String args[]){
        
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int  marks[]  = new int[n];
        // for(int i=1; i<=n; i++){
        // System.out.println(marks[i]);
        // }
        int marks[] = {92, 95, 84};
        update(marks);

        for(int i=0; i<marks.length; i++){
            System.out.println (marks[i]);
        }
    }
}
