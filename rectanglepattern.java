import java.util.*;

public class rectanglepattern {
    public static void main(String[] args){
        int n = 5,m=5;
    for(int i=1;i<=n;i++){
        for( int j=1;j<=m;j++){
            // if(i>1 && i<n){
            //     if(j>1 && j<m){
                
            //     System.out.print(" ");
            //     continue;
            //     }
            // }
            if(i==1 || i==n || j==1 || j==m){
            System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
        }
         System.out.println();
    }
    
}
}