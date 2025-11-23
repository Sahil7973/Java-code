import java.util.Scanner;

public class arraySpiral {
    // public static void spiral(int matrix[][]){
        // int SR=0;
        // int ER=matrix.length-1;
        // int SC= 0;
        // int EC= matrix[0].length-1;

        // while(SR <= ER && SC<=EC){
        //     for(int i=SC; i<=EC; i++){//top
        //         System.out.print(matrix[SR][i]+" ");
        //     }
        //     for(int j= SR+1; j<= ER; j++){//right
               
        //         System.out.print(matrix[j][EC]+" ");
        //     }
        //     for(int i= EC-1; i>= SC; i--){//bottom
        //          if(SR==ER){
        //             break;
        //         }
        //         System.out.print(matrix[ER][i]+" ");
        //     }
        //     for(int j=ER-1; j>=SR+1;j--){//left
        //         if(SC==EC){
        //             break;
        //         }
        //         System.out.print(matrix[j][SC]+" ");
        //     }
        //     SR++;
        //     SC++;
        //     EC--;
        //     ER--;
        // }
        
        public static int diagSum(int matrix[][]){
            int sum=0;
            for(int i=0; i<matrix.length; i++){
                sum+= matrix[i][i];
                if(i != matrix.length-1-i){
                    sum+= matrix[i][matrix.length-1-i];
                }
                
            }
            System.out.println(sum);
            return sum;
        }

         
        public static void main(String[] args) {
        
            int matrix[][]={{1,2,3,10},
                        { 4,5,6,20},
                        {7,8,9,30},
                    {11,12,13,14}};
            diagSum(matrix);
        }
    }
    
    

