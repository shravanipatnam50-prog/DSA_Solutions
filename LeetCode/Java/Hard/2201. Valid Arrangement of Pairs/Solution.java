class Solution {
    public int[][] validArrangement(int[][] pairs) 
    {
        HashMap<Integer, ArrayList<Integer>> map=new HashMap<>();
        HashMap<Integer, Integer> degree=new HashMap<>();
        for (int[] p:pairs) 
        {
            int u=p[0];
            int v=p[1];
            map.putIfAbsent(u,new ArrayList<>());
            map.get(u).add(v);
            degree.put(u, degree.getOrDefault(u,0)+1);
            degree.put(v, degree.getOrDefault(v,0)-1);
        }
        int start=pairs[0][0];
        for(int x:degree.keySet()) 
        {
            if(degree.get(x)==1) 
            {
                start=x;
                break;
            }
        }
        Stack<Integer> st=new Stack<>();
        ArrayList<Integer> path=new ArrayList<>();
        st.push(start);
        while(!st.isEmpty()) 
        {
            int x=st.peek();
            if(map.containsKey(x) && !map.get(x).isEmpty()) 
            {
                int y=map.get(x).remove(map.get(x).size()-1);
                st.push(y);
            }
            else
            {
                path.add(st.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans=new int[pairs.length][2];
        for (int i=0;i<pairs.length;i++) 
        {
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
        return ans;
    }
}
