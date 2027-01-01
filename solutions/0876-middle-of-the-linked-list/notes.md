# 876 链表的中间结点

- **链接**：https://leetcode.cn/problems/middle-of-the-linked-list/
- **日期**：2027-01-01
- **结果**：AC（力扣提交通过）

## 思路

`slow`、`fast` 都从头出发：每轮 `slow` 走 1 步、`fast` 走 2 步。`fast` 到达末尾时，`slow` 正好在中间：

- 奇数个节点：`fast` 到最后一个节点时停止，`slow` 在正中间；
- 偶数个节点：`fast` 走出末尾变成 `null`，`slow` 停在两个中间结点中的**后一个**，正好符合力扣要求。

## 关键点

- 循环条件核心是 `fast != null && fast.next != null`，这样访问 `fast.next.next` 才安全。
- 这里多写的 `slow.next != null` 没有坏处，但不是必需条件；可以简化为上面两个判断。
- 和 141 环形链表一样使用快慢指针，但停止条件不同：141 没环时 `fast` 走到 `null` / `fast.next == null`，而 876 在 `fast` 到达最后一个节点时停止即可。
- 返回 `slow` 指向的节点，不是返回下标或值。

## 复杂度

时间 `O(n)`，额外空间 `O(1)`。
