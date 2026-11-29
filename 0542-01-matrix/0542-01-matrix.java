class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int[][] dist = new int[n][m];
        for(int i = 0 ; i<n; i++){
            for(int j = 0 ; j<m ; j++){
                if(mat[i][j] == 0){
                    q.offer(new int[]{i,j});
                    dist[i][j] = 0;
                }else{
                    dist[i][j] = -1; 
                }
            }
        }
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int[]direction : dir){
                int nr = r + direction[0];
                int nc = c + direction[1];
            if(nr >= 0 && nc >= 0 && nr < n && nc <m && dist[nr][nc] == -1){
                dist[nr][nc] = dist[r][c] + 1;
                q.offer(new int[]{nr,nc});
            }
            }
        }
        return dist;
    }
}