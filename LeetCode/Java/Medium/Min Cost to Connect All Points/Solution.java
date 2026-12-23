class Solution {
    int parent[];
    int find(int x) {
        if(parent[x] == x)
            return x;

        return parent[x] = find(parent[x]);
    }

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        parent = new int[n];

        for(int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Store all possible edges
        java.util.ArrayList<int[]> edges =
            new java.util.ArrayList<>();

        for(int i = 0; i < n; i++) {

            for(int j = i + 1; j < n; j++) {

                int cost = Math.abs(points[i][0] - points[j][0])
                         + Math.abs(points[i][1] - points[j][1]);

                edges.add(new int[]{cost, i, j});
            }
        }

        // Sort edges by cost
        edges.sort((a, b) -> Integer.compare(a[0], b[0]));

        int totalCost = 0;
        int count = 0;

        // Kruskal's algorithm
        for(int[] edge : edges) {

            int cost = edge[0];
            int u = edge[1];
            int v = edge[2];

            int rootU = find(u);
            int rootV = find(v);

            if(rootU != rootV) {

                parent[rootU] = rootV;

                totalCost += cost;
                count++;

                if(count == n - 1)
                    break;
            }
        }

        return totalCost;
    }
}