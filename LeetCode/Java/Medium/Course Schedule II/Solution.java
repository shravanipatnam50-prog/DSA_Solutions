class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Build graph
        for(int i = 0; i < prerequisites.length; i++) {

            int a = prerequisites[i][0];
            int b = prerequisites[i][1];

            adj.get(b).add(a);
        }

        // Calculate indegree
        int[] indegree = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            for(int j = 0; j < adj.get(i).size(); j++) {

                int neighbour = adj.get(i).get(j);

                indegree[neighbour]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        // Add nodes with indegree 0
        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        // Kahn's Algorithm
        while(!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for(int i = 0; i < adj.get(node).size(); i++) {

                int neighbour = adj.get(node).get(i);

                indegree[neighbour]--;

                if(indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        // Check cycle
        if(ans.size() != numCourses) {
            return new int[0];
        }

        // Convert ArrayList to int[]
        int[] result = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }
}