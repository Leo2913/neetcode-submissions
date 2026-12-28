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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0){
            return null;
        }
        if(lists.length == 1){
            return lists[0];
        }
        ListNode res = divide(lists, 0, lists.length - 1);
        return res;
    }
    
    private ListNode divide(ListNode[] lists, int left, int right){
        if(left == right){
            return lists[left];
        }
        int mid = left + (right - left) / 2;
        ListNode l1 = divide(lists, left, mid);
        ListNode l2 = divide(lists, mid + 1, right);
        return mergeLists(l1, l2);
    }

    private ListNode mergeLists(ListNode node1, ListNode node2){
        if(node1 == null){
            return node2;
        }
        if(node2 == null){
            return node1;
        }
        ListNode dummy = new ListNode();
        ListNode p1 = node1;
        ListNode p2 = node2;
        ListNode cur = (node1.val < node2.val)? node1 : node2;
        dummy.next = cur;
        while(p1 != null && p2 != null){
            if(p1.val < p2.val){
                ListNode temp = p1;
                p1 = p1.next;
                cur.next = temp;
                cur = cur.next;
            }else{
                ListNode temp = p2;
                p2 = p2.next;
                cur.next = temp;
                cur = cur.next;
            }
        }
        if(p1 != null){
            cur.next = p1;
        }else if(p2 != null){
            cur.next = p2;
        }
        return dummy.next;
    }
}
