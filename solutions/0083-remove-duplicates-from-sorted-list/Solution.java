/**
 * 83. 删除排序链表中的重复元素
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-list/
 * 2026-12-30 · AC
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
import java.util.HashSet;

public class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode sentinel = new ListNode();
        sentinel.next = head;
        HashSet<Integer> seen = new HashSet<>();
        ListNode tail = sentinel;

        while (head != null) {
            if (seen.contains(head.val)) {
                head = head.next;
                if (head == null) {
                    tail.next = null;
                    return sentinel.next;
                }
                continue;
            }

            seen.add(head.val);
            tail.next = head;
            tail = tail.next;
            head = tail.next;
        }
        return sentinel.next;
    }
}
