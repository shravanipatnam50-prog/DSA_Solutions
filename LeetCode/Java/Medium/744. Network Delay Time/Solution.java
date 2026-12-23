class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build directed graph
        for(int edge[] : times) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            adj.get(u).add(new int[]{v, wt});
        }

        int dist[] = new int[n + 1];

        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        dist[k] = 0;

        pq.add(new int[]{k, 0});

        while(!pq.isEmpty()) {

            int arr[] = pq.poll();

            int node = arr[0];
            int curr_dist = arr[1];

            if(curr_dist > dist[node])
                continue;

            for(int al[] : adj.get(node)) {

                int adj_node = al[0];
                int adj_dist = al[1];

                if(curr_dist + adj_dist < dist[adj_node]) {

                    dist[adj_node] = curr_dist + adj_dist;

                    pq.add(new int[]{adj_node, dist[adj_node]});
                }
            }
        }

        int ans = 0;

        for(int i = 1; i <= n; i++) {

            if(dist[i] == Integer.MAX_VALUE)
                return -1;

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
