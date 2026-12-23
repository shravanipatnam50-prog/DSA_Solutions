class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ArrayList<Integer> arr = new ArrayList<>();
        // Store linked list values
        ListNode temp = head;

        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }

        // Reverse the required portion
        int i = left - 1;
        int j = right - 1;

        while (i < j) {
            int t = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, t);

            i++;
            j--;
        }

        // Create a new linked list
        ListNode dummy = new ListNode(0);
        temp = dummy;

        for (int x = 0; x < arr.size(); x++) {
            temp.next = new ListNode(arr.get(x));
            temp = temp.next;
        }

        return dummy.next;
    }
}