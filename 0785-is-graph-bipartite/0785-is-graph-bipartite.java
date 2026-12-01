class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color,-1);
        Queue<Integer> kyu = new ArrayDeque<>();
        //1-red
        //0-black
        for(int i = 0 ; i<n ; i++){
            if(color[i]!=-1){
                continue;
            }
            color[i] = 0;
            kyu.offer(i);
            while(!kyu.isEmpty()){
                int node = kyu.poll();
                for(int modes : graph[node]){
                    if(color[modes] == -1){
                        if(color[node] == 0){
                            color[modes] = 1;
                        }else{
                            color[modes] = 0;
                        }
                        kyu.offer(modes);
                    }else if (color[node] == color[modes]){
                        return false;
                    }
                }
            }
    }
    return true;

    }
}