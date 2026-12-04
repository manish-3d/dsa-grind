class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0 ; i<graph.length ; i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[graph.length];
        for(int i = 0; i<graph.length ; i++){
            for(int monk : graph[i]){
                adj.get(monk).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> kiu = new ArrayDeque<>();
        for(int i = 0 ; i<graph.length ; i++){
            if(indegree[i] == 0 ){
                kiu.offer(i);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!kiu.isEmpty()){
            int curr = kiu.poll();
            ans.add(curr);
            for(int yeah : adj.get(curr)){
                indegree[yeah]--;
                if(indegree[yeah]==0){
                    kiu.offer(yeah);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}