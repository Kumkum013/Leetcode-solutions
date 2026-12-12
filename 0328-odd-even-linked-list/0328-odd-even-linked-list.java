class Solution {
    public ListNode oddEvenList(ListNode head) {

        // Handle edge cases
        if(head == null || head.next == null) {
            return head;
        }

        // Initialize pointers
        ListNode odd = head;
        ListNode even = head.next;

        // Maintain the starting point of even list
        ListNode evenHead = even;

        while(even != null && even.next != null) {

            // Change pointers for odd list
            odd.next = even.next;
            odd = odd.next;

            // Change pointers for even list
            even.next = odd.next;
            even = even.next;
        }

        // Attach even list after odd list
        odd.next = evenHead;

        return head;
    }
}