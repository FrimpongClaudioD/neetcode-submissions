class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode left = dummy;
        ListNode right = head;

        // Move 'right' n steps ahead
        for (int i = 0; i < n; i++) {
            right = right.next;
        }

        // Move both until 'right' reaches the end
        while (right != null) {
            left = left.next;
            right = right.next;
        }

        // Remove the nth node from the end
        left.next = left.next.next;

        return dummy.next;
    }
}