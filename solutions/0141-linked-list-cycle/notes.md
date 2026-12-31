# 141 环形链表

- **链接**：https://leetcode.cn/problems/linked-list-cycle/
- **日期**：2026-12-31
- **结果**：AC（力扣提交通过，HashSet 版）

## 思路

用 `HashSet<ListNode> seen` 记录走过的节点引用，`current` 从头开始一路 `current = current.next`：

- `current == null`：走到尽头，没有环，返回 `false`；
- `seen.contains(current)` 为 `true`：同一个节点又走到了，说明有环，返回 `true`；
- 否则把当前节点加入 `seen`，继续往前。

时间是 `O(n)`，额外空间是 `O(n)`。

## 关键点

- HashSet 里存的是**节点引用**，判断的也是同一个节点对象是否重复，不是 `val` 重复；值相同不代表有环。
- 空链表直接返回 `false`；单节点没有自环时也返回 `false`。
- `ListNode` 没有重写 `equals` / `hashCode`，HashSet 默认按对象身份区分节点，恰好适合这题。
- 这版先保证正确。随后写的快慢指针版（`slow` 一步、`fast` 两步）也在力扣 AC，额外空间降到 `O(1)`，见 [optimized/Solution.java](optimized/Solution.java) 和 [optimized/notes.md](optimized/notes.md)。

## 复杂度

时间 `O(n)`，额外空间 `O(n)`（`HashSet` 存节点引用）。
