public class backtrackingSuduko {
    public static void main(String args[]){
        int suduko[][] ={  {7, 0, 0, 0, 0, 0, 2, 0, 0},   
        {4, 0, 2, 0, 0, 0, 0, 0, 3},   
        {0, 0, 0, 2, 0, 1, 0, 0, 0},   
        {3, 0, 0, 1, 8, 0, 0, 9, 7},   
        {0, 0, 9, 0, 7, 0, 6, 0, 0},   
        {6, 5, 0, 0, 3, 2, 0, 0, 1},   
        {0, 0, 0, 4, 0, 9, 0, 0, 0},   
        {5, 0, 0, 0, 0, 0, 1, 0, 6},   
        {0, 0, 6, 0, 0, 0, 0, 0, 8}   
     };
     if(sudCheck(suduko,0 ,0)){
        System.out.println("solution exist");
        printsuduko(suduko);
     }
     else{
        System.out.println("solution doesn't exist");
     }
    }
    public static void printsuduko(int suduko[][]) {
    for(int i=0; i<suduko.length; i++){
        for(int j=0; j<suduko.length; j++){
            System.out.print(suduko[i][j]+" ");
        }
        System.out.println();
    }
    }

    public static boolean sudCheck(int suduko[][], int row, int col){
        //Base case
        // if(row ==9 && col == 9){
        //     return true;
        // }
        if(row == 9){
            return true;
        }

        int nextRow = row, nextCol = col+1;
        if(col+1==9){
            nextCol = 0;
            nextRow = row+1;
        }

        if(suduko[row][col] != 0){
            return sudCheck(suduko, nextRow, nextCol);
        }

        for(int digit=0; digit<=9; digit++){
            if(isSafe(suduko, row, col, digit)){
                    suduko[row][col]=digit;
                    if(sudCheck(suduko, nextRow, nextCol)){
                        return true;
                    }
            }
                    suduko[row][col]=0;
        }
        return false;
    }
    public static boolean isSafe(int suduko[][], int row, int col, int digit){
        //col
        for(int j=0; j<=8; j++){
            if(suduko[row][j]==digit){
                return false;
            }
        }
        //row
        for(int i=0; i<=8; i++){
            if(suduko[i][col]==digit){
                return false;
            }
        }
        //check in grid
        int sr = (row/3)*3;
        int sc = (col/3)*3;
        for(int i=sr; i<sr+3;i++){
            for(int j =sc; j<sc+3; j++){
                if(suduko[i][j]==digit){
                    return false;
                }
            }
        }
        return true;
    }
    
}
