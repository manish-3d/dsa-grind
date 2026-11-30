class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1]==1){
            return -1;
        }
        int[][] direction = {{1, -1},{-1, 1},{1,0},{-1,0},{1,1},{-1,-1},{0,1},{0,-1}};
        int path=1;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0,0});
        grid[0][0]= 1;

        while(!q.isEmpty()){
            int s = q.size();
        for(int i = 0 ; i<s ; i++){
            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];
            for(int[] dir : direction){
                int nr = row + dir[0];
                int nc = col + dir[1];
                if(row == n-1 && col == n-1){
                    return path;
                }
                if(nr >= 0 && nc >=0 && nr <grid.length && nc <grid[0].length&& grid[nr][nc]==0){
                    q.offer(new int[]{nr,nc});
                    grid[nr][nc] = 1;
                }
            }
        }
        path++;
        }
        return -1;
    }

}