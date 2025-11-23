
public class backtracking {
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // int[] arr = new int[5];

    // ChangeArr(arr, 0, 1);
    // printArr(arr);
    // }
    // public static void ChangeArr(int arr[], int i, int val){
    // if(i==arr.length){
    // printArr(arr);
    // return;
    // }
    // arr[i]=val;
    // ChangeArr(arr, i+1, val+1);
    // arr[i]=arr[i]-2;
    // }
    // public static void printArr(int arr[]) {
    // for(int i=0; i<arr.length; i++){
    // System.out.print(arr[i]+" ");
    // }
    // System.out.println();
    // }

    /// string subset

    public static void subset(String str, String ans, int i) {
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }
        subset(str, ans + str.charAt(i), i + 1);
        subset(str, ans, i + 1);
    }

    public static void permutation(String str, String ans) {
        if (str.length() == 0) {
            System.out.println(ans);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            String NewStr = str.substring(0, i) + str.substring(i + 1);
            permutation(NewStr, ans + curr);
        }
    }








    /// ********************************N-Queen Problem */



    

    // /**
    //  * @param board
    //  * @param row
    //  */
    // public static boolean Nqueen(char board[][], int row){
    //     if(row == board.length){
    //         count++;
    //         // printBoard(board);
    //         return true;
    //     }
    //     for(int j=0; j<board.length;j++){
    //         if(isSafe(board,row,j)){
    //             board[row][j]='Q';
    //             if(Nqueen(board, row+1)){
    //                 return true ;
    //             }else{
    //                 board[row][j]='.';
    //             }
    //         }
    //     }
    //     return false;
    // }
    // public static void printBoard(char board[][]){
    //     System.out.println("-------------------chess-------------------");
    //     for(int i=0; i<board.length; i++){
    //         for(int j=0; j<board.length; j++){
    //             System.out.print(board[i][j]+" ");
    //         }
    //         System.out.println();
    //     }
    // }
    // public static boolean isSafe(char board[][], int row, int col){
    //     //vertical check
    //     for(int i=row-1; i>=0; i--){
    //         if(board[i][col]=='Q'){
    //             return false;
    //         }
    //     }
    //     //diagonal left
    //     for(int i =row-1, j=col-1; i>=0 && j>=0; j--,i--){
    //         if(board[i][j] == 'Q'){
    //             return false;
    //         }
    //     }
    //     //diagonal right
    //     for(int i =row-1, j=col+1; i>=0 && j<board.length; j++,i--){
    //         if(board[i][j] == 'Q'){
    //             return false;
    //         }
    //     }
    //     return true;
    // }


    // static int count=0;
    // public static void main(String args[]){

    //     String str = "abc";
        
    //     // subset(str, "", 0);
    //     // permutation(str, "");
    //     int n = 4;
    //     char board[][] = new char[n][n];
    //     for(int i=0;i<board.length; i++){
    //         for(int j = 0; j<board.length; j++){
    //             board[i][j]='.';
    //         }
    //     }
    //     if(Nqueen(board, 0)){
    //         System.out.println("solution is possible");
    //         printBoard(board);
    //     }
    //     else{
    //         System.out.println("solution is not posssible");
    //     }
    //     System.out.println("no. of ways "+count);
    // }


    //******************************** grid ways**********************************/
    public static void main(String[] args) {
        int n =3, m=3;
        System.out.println(gridways(0,0,n,m));
    } 
    public static int gridways(int i, int j, int n, int m){
        if(i==n-1 && j==m-1){
            return 1;
        }
        else if(i==n || j==m){
            return 0;
        }
        int w1 = gridways(i+1, j, n, m);
        int w2 = gridways(i, j+1, n, m);
        return w1+w2;
    }
}
