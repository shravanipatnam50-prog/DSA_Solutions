
import java.util.*;
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        ArrayList<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
        for (List<Integer> p : pairs) {
            int a = p.get(0), b = p.get(1);
            graph[a].add(b);
            graph[b].add(a);
        }
        boolean[] visited = new boolean[n];
        char[] arr = s.toCharArray();
        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            ArrayList<Integer> index = new ArrayList<>();
            ArrayList<Character> chars = new ArrayList<>();
            Stack<Integer> st = new Stack<>();
            st.push(i);
            visited[i] = true;
            while (!st.isEmpty()) {
                int x = st.pop();
                index.add(x);
                chars.add(arr[x]);
                for (int y : graph[x]) {
                    if (!visited[y]) {
                        visited[y] = true;
                        st.push(y);
                    }
                }
            }
            Collections.sort(index);
            Collections.sort(chars);
            for (int j = 0; j < index.size(); j++) {
                arr[index.get(j)] = chars.get(j);
            }
        }
        return new String(arr);
    }
}
