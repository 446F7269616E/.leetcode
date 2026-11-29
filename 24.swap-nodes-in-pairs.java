/*
 * @lc app=leetcode id=24 lang=java
 *
 * [24] Swap Nodes in Pairs
 */

// @lc code=start


  class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
   }

class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode cal = head;
        ListNode mid;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        //无需判断head是否为空

        while (cal != null && cal.next != null) {
            mid = cal.next;
            //暂存2号节点
            cal.next = cal.next.next;
            //1号节点接3号节点
            mid.next = cal;
            //2号节点接1号节点
            prev.next = mid;
            //头节点接2号节点防止链表断裂
            prev = cal;
            //将已交换位置的1号节点作为新头节点
            cal = cal.next;
            //将计算节点改为3号节点
    
        }
        return dummy.next;
    }
}
// @lc code=end

