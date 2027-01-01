/**
 * 234. 回文链表 · 找中点后反转右半
 * https://leetcode.cn/problems/palindrome-linked-list/
 * 2027-01-01 · AC（力扣提交通过）
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
public class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode cur = slow;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        ListNode left = head;
        ListNode right = prev;
        while (right != null) {
            if (left.val != right.val) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
}
