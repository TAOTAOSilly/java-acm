/**
 * 83. 删除排序链表中的重复元素 · O(1) 额外空间写法
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-list/
 * 2026-12-30 · 本地验证通过；原 AC 版见 ../Solution.java
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
public class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        while (cur != null && cur.next != null) {
            if (cur.val == cur.next.val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return head;
    }
}
