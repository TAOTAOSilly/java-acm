# 83 删除排序链表中的重复元素

- **链接**：https://leetcode.cn/problems/remove-duplicates-from-sorted-list/
- **日期**：2026-12-30
- **结果**：AC（力扣提交通过）

## 思路

引入 `sentinel` 哨兵节点统一处理头节点，`tail` 指向已经去重后的最后一个节点。用 `HashSet<Integer> seen` 记录已经保留过的值，从左到右扫描：

- `seen` 里没有当前值：加入 `seen`，把当前节点接到 `tail.next`，`tail` 前进；
- 已经出现过：跳过当前节点（`head = head.next`）。

如果跳过的同时发现后面没有节点了，就把 `tail.next = null` 断开，否则 `tail` 还指着旧的重复节点。循环结束返回 `sentinel.next`。

这版是把前两题学到的哨兵和 `HashSet` 直接组合起来，迁移得很顺。

## 关键点

- 空链表、单节点时循环和返回都能统一处理，不需要额外 `if`。
- 跳过末尾重复节点时一定要 `tail.next = null`，不然最后保留的节点仍连着被跳过的节点。
- 这题链表已经有序，其实可以不用 `HashSet`：只用 `cur`，相同就 `cur.next = cur.next.next`，不同就 `cur = cur.next`，额外空间 `O(1)`。这个更优写法已经收录在 [optimized/Solution.java](optimized/Solution.java)（本地验证通过）。

## 复杂度

本版：时间 `O(n)`，额外空间 `O(n)`（`HashSet`）。利用有序性的双指针版可以做到 `O(n)` 时间、`O(1)` 额外空间。
