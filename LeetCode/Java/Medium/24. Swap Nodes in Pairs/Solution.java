class Solution {
    public ListNode swapPairs(ListNode head) {
        // Step 1: Store values in ArrayList
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode temp = head;
        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }
        // Step 2: Swap adjacent elements
        for (int i = 0; i < arr.size() - 1; i += 2) {
            int t = arr.get(i);
            arr.set(i, arr.get(i + 1));
            arr.set(i + 1, t);
        }

        // Step 3: Create new linked list
        ListNode dummy = new ListNode(0);
        temp = dummy;
        for (int i = 0; i < arr.size(); i++) {
            temp.next = new ListNode(arr.get(i));
            temp = temp.next;
        }
        return dummy.next;
    }
}