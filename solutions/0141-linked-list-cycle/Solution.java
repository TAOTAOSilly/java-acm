/**
 * 141. 环形链表
 * https://leetcode.cn/problems/linked-list-cycle/
 * 2026-12-31 · AC
 *
 * 力扣已提供 ListNode 定义，这里只保存提交的 Solution 类。
 */
import java.util.HashSet;

public class Solution {
    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> seen = new HashSet<>();
        ListNode current = head;
        while (current != null) {
            if (seen.contains(current)) {
                return true;
            }
            seen.add(current);
            current = current.next;
        }
        return false;
    }
}
