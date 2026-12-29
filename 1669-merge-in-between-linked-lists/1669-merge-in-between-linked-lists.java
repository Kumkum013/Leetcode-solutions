/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
         ListNode current = list1;

    // Reach the node just before index a
    for (int i = 0; i < a - 1; i++) {
        current = current.next;
    }

    // Store the node just after index b
    ListNode after = current;
    for (int i = 0; i < b - a + 2; i++) {
        after = after.next;
    }

    // Connect list1 to the beginning of list2
    current.next = list2;

    // Reach the last node of list2
    ListNode temp = list2;
    while (temp.next != null) {
        temp = temp.next;
    }

    // Connect the last node of list2 to the remaining list1
    temp.next = after;

    return list1;
        
    }
}