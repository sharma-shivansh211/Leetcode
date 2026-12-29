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
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int idx = 0;
        while(temp != null){
            temp = temp.next;
            idx++;
        }
        if(idx % 2 == 0 ) idx = (idx/2);
        else idx = (idx+1)/2 -1;
        temp = head;
        while(idx != 0){
            temp = temp.next;
            idx--;
        }
        return temp;
    }
}