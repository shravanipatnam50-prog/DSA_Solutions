/* 
class Solution {
    public int largestRectangleArea(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> pse = new ArrayList<>();
        ArrayList<Integer> nse = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        // Find Previous Smaller Element index
        for(int i = 0; i < n; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                pse.add(-1);
            }
            else
            {
                pse.add(st.peek());
            }
            st.push(i);
        }
        st.clear();
        // Find Next Smaller Element index
        for(int i = n-1; i >= 0; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }
            if(st.isEmpty())
            {
                nse.add(n);
            }
            else
            {
                nse.add(st.peek());
            }
            st.push(i);
        }

        // Calculate maximum area
        int max = 0;
        for(int i = 0; i < n; i++)
        {
            int width = nse.get(n-1-i) - pse.get(i) - 1;
            int area = arr[i] * width;
            max = Math.max(max, area);
        }

        return max;
    }
}
 */
/*
 class Solution {
    public int largestRectangleArea(int[] arr) {
        int n = arr.length;

        ArrayList<Integer> pse = new ArrayList<>();
        ArrayList<Integer> nse = new ArrayList<>();

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++)
        {
            pse.add(-1);
            nse.add(n);
        }

        // PSE indices
        for(int i = 0; i < n; i++)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }

            if(!st.isEmpty())
            {
                pse.set(i, st.peek());
            }

            st.push(i);
        }

        st.clear();

        // NSE indices
        for(int i = n-1; i >= 0; i--)
        {
            while(!st.isEmpty() && arr[st.peek()] >= arr[i])
            {
                st.pop();
            }

            if(!st.isEmpty())
            {
                nse.set(i, st.peek());
            }

            st.push(i);
        }

        int max = 0;

        for(int i = 0; i < n; i++)
        {
            int l = pse.get(i);
            int r = nse.get(i);

            int width = r - l - 1;
            int area = arr[i] * width;

            max = Math.max(max, area);
        }

        return max;
    }
}*/

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        int max = 0;

        for(int i = 0; i <= n; i++) {
            int curr;

            if(i == n) {
                curr = 0;
            } else {
                curr = heights[i];
            }

            while(!st.isEmpty() && heights[st.peek()] > curr) {
                int height = heights[st.pop()];

                int right = i;
                int left;

                if(st.isEmpty()) {
                    left = -1;
                } else {
                    left = st.peek();
                }

                int width = right - left - 1;
                int area = height * width;

                max = Math.max(max, area);
            }

            st.push(i);
        }

        return max;
    }
}
