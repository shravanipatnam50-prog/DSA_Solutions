class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++)
        {
            adj.add(new ArrayList<>());
        }
        // Build graph
        for(int i = 0; i < prerequisites.length; i++) {
            int a = prerequisites[i][0];
            int b = prerequisites[i][1];
            adj.get(b).add(a);
        }
        int[] indegree = new int[numCourses];
        for(int i = 0; i < numCourses; i++) {
            for(int j = 0; j < adj.get(i).size(); j++) {
                int neighbour = adj.get(i).get(j);
                indegree[neighbour]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        // Add courses with indegree 0
        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }
        int count = 0;

        // BFS
        while(!q.isEmpty()) {

            int node = q.poll();

            count++;

            for(int i = 0; i < adj.get(node).size(); i++) {

                int neighbour = adj.get(node).get(i);

                indegree[neighbour]--;

                if(indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        return count == numCourses;
    }
}