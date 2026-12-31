/**
 * 141. 环形链表 · 快慢指针（O(1) 额外空间）
 * https://leetcode.cn/problems/linked-list-cycle/
 * 2026-12-31 · AC（力扣提交通过）
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}
