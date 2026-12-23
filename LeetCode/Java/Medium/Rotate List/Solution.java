class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 1: Store original nodes
        ArrayList<ListNode> arr = new ArrayList<>();

        ListNode temp = head;

        while (temp != null) {
            arr.add(temp);
            temp = temp.next;
        }

        // Step 2: Calculate effective rotations
        int n = arr.size();
        k = k % n;

        if (k == 0) {
            return head;
        }

        // Step 3: Find new head index
        int index = n - k;

        // Step 4: Relink original nodes
        arr.get(n - 1).next = arr.get(0);

        arr.get(index - 1).next = null;

        return arr.get(index);
    }
}