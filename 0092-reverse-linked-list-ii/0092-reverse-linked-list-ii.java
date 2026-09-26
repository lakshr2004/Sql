class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if(head == null || left == right) {
            return head;
        }

        ListNode t = head;
        ListNode prev = null;
        int pos = 1;

        // left node tak jao
        while(pos < left) {
            prev = t;
            t = t.next;
            pos++;
        }

        // reversal start
        ListNode curr = t;
        ListNode before = prev;

        while(pos <= right) {
            ListNode next = curr.next;

            curr.next = before;

            before = curr;
            curr = next;

            pos++;
        }

        // agar left = 1 hai
        if(prev == null) {
            head = before;
        } else {
            prev.next = before;
        }

        // old left node ab reversed part ka last node hai
        t.next = curr;

        return head;
    }
}