class Solution {
    int[] parent;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        this.parent = new int[n+1];
        for(int i = 1 ; i<=n ; i++){
            parent[i] = i;
        }
        for(int[]wow : edges){
            int u = wow[0];
            int v = wow[1];
            int pu = find(u);
            int pv = find(v);
        if(pu == pv ){
            return wow;
        }
        parent[pv] = pu; 
        }
        return parent;
    }
    public int find(int x ){
        if(parent[x]==x){
            return x;
        }
        return find(parent[x]);
    }
}