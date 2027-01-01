/**
 * 234. 回文链表 · 边找中点边反转左半（一趟）
 * https://leetcode.cn/problems/palindrome-linked-list/
 * 2027-01-01 · AC（力扣提交通过）
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
public class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;

            ListNode next = slow.next;
            slow.next = prev;
            prev = slow;
            slow = next;
        }

        if (fast != null) {
            slow = slow.next; // 奇数长度：跳过中间节点
        }

        while (prev != null) {
            if (slow.val != prev.val) {
                return false;
            }
            slow = slow.next;
            prev = prev.next;
        }
        return true;
    }
}
