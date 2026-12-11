class Solution {
    public int pairSum(ListNode head) 
    {
        ArrayList<Integer> al=new ArrayList<>();
        ListNode temp=head;
        while(temp != null) 
        {
            al.add(temp.val);
            temp = temp.next;
        }
        int left=0;
        int right=al.size()-1;
        int max=0;
        while(left<right) 
        {
            int sum=al.get(left)+al.get(right);
            if(sum > max) 
            {
                max = sum;
            }
            left++;
            right--;
        }
        return max;
    }
}
