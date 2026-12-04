
class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            ans.add(new ArrayList<>());
        }

        int[] indegree = new int[n];

        for (int[] x : edges) {
            int u = x[0];
            int v = x[1];

            adj.get(u).add(v);
            indegree[v]++;
        }

        Queue<Integer> qbox = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                qbox.offer(i);
            }
        }

        while (!qbox.isEmpty()) {
            int curr = qbox.poll();

            for (int wow : adj.get(curr)) {
                if (!ans.get(wow).contains(curr)) {
                    ans.get(wow).add(curr);
                }

                for (int ancestor : ans.get(curr)) {
                    if (!ans.get(wow).contains(ancestor)) {
                        ans.get(wow).add(ancestor);
                    }
                }
                indegree[wow]--;

                if (indegree[wow] == 0) {
                    qbox.offer(wow);
                }
            }
        }
        for (List<Integer> list : ans) {
            Collections.sort(list);
        }

        return ans;
    }
}
