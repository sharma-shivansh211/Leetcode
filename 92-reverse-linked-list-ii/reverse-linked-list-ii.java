class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode back = dummy;
        for (int i = 1; i < left; i++) back = back.next;
        ListNode curr = back.next;
        ListNode prev = null;
        for (int i = 0; i < right - left + 1; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        back.next.next = curr;
        back.next = prev;

        return dummy.next;
    }
}