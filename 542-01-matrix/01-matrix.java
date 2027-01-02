class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Queue<int[]> q = new LinkedList<>();
        int ans[][] = new int[n][m];
        int vis[][] = new int[n][m];
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
              if(mat[i][j] == 0){
                 q.add(new int[]{i,j});
                 vis[i][j] = 1;
              }
            }
        }
        int dir[][] = {
            {1,0},
            {-1,0},
            {0,1},
            {0,-1}
        };
        while(!q.isEmpty()){
             int curr[] = q.poll();
             int r = curr[0];
             int c = curr[1];
             for(int d[] : dir){
               int ni = r + d[0];
               int nj = c + d[1];
               if(ni >= 0 && ni < n && nj >= 0 && nj < m && vis[ni][nj] == 0 ){
                vis[ni][nj] = 1; 
                ans[ni][nj] = ans[r][c]+1;
                q.add(new int[]{ni,nj});
               }
             }
           
        }
        return ans;
    }
}