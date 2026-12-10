class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Step 1: Create dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Step 2: Initialize two pointers
        ListNode slow = dummy;
        ListNode fast = dummy;

        // Step 3: Move fast n steps ahead
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Step 4: Move both pointers together
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Step 5: Delete the nth node
        slow.next = slow.next.next;

        // Step 6: Return updated head
        return dummy.next;
    }
}