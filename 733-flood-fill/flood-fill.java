class Solution {
    public int[][] floodFill(int[][] grid, int sr, int sc, int color) {
        int count = 0;
        int n = grid.length;
        int m = grid[0].length;
        int c = grid[sr][sc];
        if( c == color)
          return grid;
        dfs(c,sr,sc,grid,color);
        return grid;
    }
    public void dfs(int c,int i , int j , int [][] grid , int color){
        int n = grid.length;
        int m = grid[0].length;
        if(i < 0 || j < 0 || i >= n || j >= m || grid[i][j] !=  c)
          return;
        grid[i][j] = color;
        dfs(c,i+1 , j ,grid,color);
        dfs(c,i-1 , j ,grid,color);
        dfs(c,i , j+1 ,grid,color);
        dfs(c,i , j-1 ,grid,color);

    }
}