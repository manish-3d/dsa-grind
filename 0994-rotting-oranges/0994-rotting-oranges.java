class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int fresh = 0 ;
        int time = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for(int i = 0 ; i<n ;i++){
            for(int j = 0 ; j<m ; j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                }else if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty() && fresh != 0 ){
            int size = q.size();
        for(int i = 0 ; i<size ; i++){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int[]directions :dir){
                int nr  = r + directions[0];
                int nc = c + directions[1];
                if(nr>= 0 && nc >= 0 && nr <n && nc <m && grid[nr][nc]==1){
                    grid[nr][nc] = 2;
                    q.offer(new int[]{nr,nc});
                    fresh--;
                }
            }
        }
        time++;
     }
        if (fresh == 0){
            return time;
        }
        return -1;
    
    }
}