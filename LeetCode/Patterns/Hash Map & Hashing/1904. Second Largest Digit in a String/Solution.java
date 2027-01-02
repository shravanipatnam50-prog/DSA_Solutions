/* class Solution {
    public int secondHighest(String s) {
        int[] arr = new int[10];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                arr[ch - '0'] = 1;
            }
        }

        int count = 0;

        for (int i = 9; i >= 0; i--) {
            if (arr[i] == 1) {
                count++;

                if (count == 2) {
                    return i;
                }
            }
        }

        return -1;
    }
}
 */


class Solution {
    public int secondHighest(String s) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int num = ch - '0';

                if (!st.contains(num)) {
                    st.push(num);
                }
            }
        }

        if (st.size() < 2) {
            return -1;
        }

        Collections.sort(st);

        return st.get(st.size() - 2);
    }
}
