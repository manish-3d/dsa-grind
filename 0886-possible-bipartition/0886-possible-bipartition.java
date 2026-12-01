class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> graph = new ArrayList<>();

for (int i = 0; i <= n; i++) {
    graph.add(new ArrayList<>());
}

for (int[] d : dislikes) {
    int u = d[0];
    int v = d[1];

    graph.get(u).add(v);
    graph.get(v).add(u);
}
int[] color = new int[n + 1];
Arrays.fill(color, -1);
Queue<Integer> kyu = new ArrayDeque<>();
    
    for(int i = 1 ; i<=n ; i++ ){
        if(color[i] != -1){
            continue;
        }
        color[i] = 0;
        kyu.offer(i);
        while(!kyu.isEmpty()){
            int node = kyu.poll();
            for(int neighbor : graph.get(node)){
                 if (color[neighbor] == -1) {
                        color[neighbor] = 1 - color[node];
                        kyu.offer(neighbor);
                    }

                    else if (color[neighbor] == color[node]) {
                        return false;
                    }
                }
            }
        }
    
    return true;

    }
}