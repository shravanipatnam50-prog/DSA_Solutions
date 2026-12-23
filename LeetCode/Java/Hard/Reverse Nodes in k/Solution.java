class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || k == 1) {
            return head;
        }

        // Step 1: Store original nodes
        ArrayList<ListNode> arr = new ArrayList<>();

        ListNode temp = head;

        while (temp != null) {
            arr.add(temp);
            temp = temp.next;
        }

        // Step 2: Reverse each complete group
        int n = arr.size();

        for (int i = 0; i + k <= n; i += k) {

            int left = i;
            int right = i + k - 1;

            while (left < right) {

                ListNode t = arr.get(left);

                arr.set(left, arr.get(right));
                arr.set(right, t);

                left++;
                right--;
            }
        }

        // Step 3: Relink original nodes
        for (int i = 0; i < n - 1; i++) {
            arr.get(i).next = arr.get(i + 1);
        }

        // Last node points to null
        arr.get(n - 1).next = null;

        return arr.get(0);
    }
}