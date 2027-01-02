class Solution {
    public int orangesRotting(int[][] grid) {
         int n = grid.length;
         int m = grid[0].length;
         Queue<int[]> q = new LinkedList<>();
         int count = 0;
         int fresh = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 2) {
                    q.add(new int[]{i,j});
                }
                else if(grid[i][j] == 1)
                 fresh++;
            }
        }
        
        int dire[][] = {
            {1,0},
            {-1,0},
            {0,1},
            {0,-1}
        };
        while(!q.isEmpty() && fresh > 0){
             int size = q.size();
             for(int i = 0 ; i < size ; i++){
                int curr[] = q.poll();
                int r = curr[0];
                int c = curr[1];
                for(int[] d : dire){
                    int ni = r + d[0];
                    int nj = c + d[1];
                    if(ni >= 0 && ni < n && nj >=0 && nj < m && grid[ni][nj]==1){
                          grid[ni][nj] = 2;
                          fresh--;
                          q.add(new int[]{ni,nj});
                    }
                }
             }
             count++;
        }
      if(fresh == 0){
        return count;
      }
     return -1;   
    }
}