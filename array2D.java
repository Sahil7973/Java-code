import java.util.*;

public class array2D {
    // findig key among the array
    public static boolean search(int matrix[][], int key){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]== key){
                    System.out.println("found at cell: "+ i +"," + j );
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }

    //finding laargest among the array
    public static void largest(int matrix[][]){
        int n= matrix.length; int m= matrix[0].length;
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(largest < matrix[i][j]){
                    largest= matrix[i][j];
                    
                }
                if(smallest > matrix[i][j]){
                    smallest= matrix[i][j];
                }
                
            }
        }
        System.out.println("largest no. is: " +largest);
        System.out.println("smallest no. is: "+ smallest);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of rows: ");
        int n = sc.nextInt();

        System.out.print("Enter no. of Columns: ");
        int m= sc.nextInt();

        int matrix[][]= new int[n][m];
         n= matrix.length; m= matrix[0].length;
       
        System.out.print("Enter elenents: ");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
       
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(matrix[i][j]+ " ");
                 
            }
            System.out.println();
        }
        System.out.print("Enter key: ");
        int key= sc.nextInt();

        search(matrix, key);
        largest(matrix);
    }
    
}
