public class backtracking_mazeProblem {
    public static void main(String[] args){
        int maze[][]= { { 1, 0, 0, 0 },
        { 1, 1, 0, 1 },
        { 0, 1, 0, 0 },
        { 1, 1, 1, 1 } };

        sol_maze(maze);
    }

    public static boolean sol_maze(int maze[][]){
        int n= maze.length;
        int sol[][] = new int[n][n];
        if(solve_Maze_untill(maze, sol, 0,0)==false){
            System.out.println("solution doesn't exist");
            return false;
        }
        printsolution(sol);
        return true;
    }

    public static boolean isSafe(int maze[][], int x, int y){
        if(x<=maze.length-1 && y<= maze.length-1 && x>=0 && y>=0 && maze[x][y]==1){
            return true;
        }
        return false;
    }

    public static boolean solve_Maze_untill(int maze[][], int sol[][], int x, int y){
        //base case to where the program reach
        if(x==maze.length-1 && y==maze.length-1 && maze[x][y]==1){
            sol[x][y]=1;
            return true;
        }

        // sol[x][y]=1;

        if(isSafe(maze,x,y)){
            // if(sol[x][y]==1){
            //     return false;//check if the current cell is already part of solution then return fslse to avoid the cycle
            // }
            sol[x][y]=1;  //if not the part of the cycle then mark as the part of the solution

            
            //move right to check the possibility
            if(x+1 < maze.length && solve_Maze_untill(maze, sol, x+1, y) ){
                return true;
            }

            //move down to check the possibilty
            if(y+1 < maze.length && solve_Maze_untill(maze, sol, x, y+1) ){
                return true;
            }
            

            sol[x][y]=0;
            return false;
        }

        return false;
    }
    /**
     * 
     */
    public static void printsolution(int sol[][]){  
        for(int i=0; i<sol.length; i++){
            for(int j=0; j<sol.length; j++){
                System.out.print(" "+sol[i][j]+" ");
            }
            System.out.println();
        }
    }
    
    
}
