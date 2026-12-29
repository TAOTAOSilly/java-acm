/**
 * 206. 反转链表 · prev / cur / next 统一写法
 * https://leetcode.cn/problems/reverse-linked-list/
 * 2026-12-29 · AC（力扣提交通过）
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
public class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;

        while (cur != null) {
            ListNode next = cur.next; // ① 先备份
            cur.next = prev;          // ② 反转当前节点的箭头
            prev = cur;               // ③ 已反转部分的头前进
            cur = next;               // ④ 当前节点前进
        }
        return prev;
    }
}
