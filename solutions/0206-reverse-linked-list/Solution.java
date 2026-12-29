/**
 * 206. 反转链表
 * https://leetcode.cn/problems/reverse-linked-list/
 * 2026-12-29 · AC
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
public class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode current = head.next;
        ListNode next = current.next;
        head.next = null;
        if (next == null) {
            current.next = head;
            return current;
        }

        while (next.next != null) {
            current.next = head;
            head = current;
            current = next;
            next = next.next;
        }
        current.next = head;
        next.next = current;
        return next;
    }
}
