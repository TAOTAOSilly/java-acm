# 141 环形链表 · 快慢指针

- **日期**：2026-12-31
- **结果**：AC（力扣提交通过）；HashSet 原解见 `../Solution.java`

## 思路

`slow`、`fast` 都从 `head` 出发，每轮 `slow` 走 1 步、`fast` 走 2 步：

```java
slow = slow.next;
fast = fast.next.next;
```

先移动再比较 `slow == fast`：

- 没有环：`fast` 先碰到 `null` 或尾节点（`fast.next == null`），循环结束返回 `false`；
- 有环：两者都进入环后，`fast` 相对 `slow` 每轮多走 1 个节点，在有限长度的环里一定会追上，返回 `true`。

不需要知道环的长度，也不需要让两者相隔半圈。`slow != null` 在这个循环里不是必需的（`fast` 走得更快，会先碰到边界），但留着不产生影响。

## 关键点

- 比较的是**节点引用**（同一个节点对象），不是 `val`。
- 必须先走一步再比较；一开始两者都在 `head`，直接比较会立即误判为有环。
- `while (fast != null && fast.next != null)` 的两个条件靠 `&&` 短路：`fast == null` 时不会再去读 `fast.next`。
- 若后面还要找环的入口，可让一个指针回到 `head`，两个都每次走一步；但本题只问有没有环，不需要这一步。

## 复杂度

时间 `O(n)`，额外空间 `O(1)`。
