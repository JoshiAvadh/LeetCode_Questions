class Solution {
    public int manhattan(int[][] points, int p1, int p2) {
        return Math.abs(points[p1][0] - points[p2][0]) + Math.abs(points[p1][1] - points[p2][1]);
    }
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1], b[1]));
        boolean[] vis = new boolean[n];

        int cost = 0;

        pq.add(new int[] {0,0});

        while(!pq.isEmpty()) {
            int[] curr = pq.remove();
            int node = curr[0];
            int wt = curr[1];

            if(vis[node]) continue;

            vis[node] = true;
            cost+= wt;

            for(int i = 0; i < n; i++) {
                if(!vis[i]) {
                    int edgeWt = manhattan(points, node, i);
                    pq.add(new int[] {i, edgeWt});
                } 
            }
        }
        return cost;
    }
}