class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) return head;

        ListNode dummy = new ListNode(0, head);
        ListNode groupPrev = dummy;

        while (true) {
            ListNode kth = getKthNode(groupPrev, k);
            if (kth == null) break; // Fewer than k nodes remaining

            ListNode groupNext = kth.next;

            // Reverse the current k nodes
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            // Reconnect the reversed group back to the list
            ListNode temp = groupPrev.next; // This is now the tail of the reversed group
            groupPrev.next = kth;           // Connect previous part to new head
            groupPrev = temp;               // Move groupPrev to the end of this group
        }

        return dummy.next;
    }

    private ListNode getKthNode(ListNode curr, int k) {
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }
}