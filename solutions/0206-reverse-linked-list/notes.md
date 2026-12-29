# 206 反转链表

- **链接**：https://leetcode.cn/problems/reverse-linked-list/
- **日期**：2026-12-29
- **结果**：AC（力扣提交通过）

## 思路

单链表只能沿 `next` 往后走，反转时要把每个节点的 `next` 指向它原来的前一个节点。关键是**改 `next` 之前先保存原来的下一个节点**，否则后面的整条链会丢。

这份 AC 代码从开头两个节点开始处理：先让 `current = head.next`、`next = current.next`，把原头节点的 `head.next` 置空；之后让 `current`、`next` 两两向前推进，逐个把箭头反接；最后把最后一个节点 `next` 接回来并返回它。

更通用的统一写法是用三个变量 `prev / cur / next`：`prev` 记录已经反转部分的新头，`cur` 是当前待处理节点；每轮先 `next = cur.next` 保存，接着 `cur.next = prev` 反转，再让 `prev`、`cur` 前进。见下面“统一写法”。

## 踩过的坑

- `head` 只是指向第一个节点的引用，不是整条链表；空链表的 `head == null`。
- 开始时忘了保存原来的 `next` 就改 `current.next`，链断掉后又形成了环。
- 边界判断写成 `head.next == null || head == null`，或者把 `||` 打成 `|`：`head == null` 时仍然会访问 `head.next` 而空指针。必须在左侧先判 `head == null`，并使用会短路的 `||`。
- 空链表、单节点、两个节点要单独照顾。

## 统一写法

这份统一写法后来也在力扣提交通过（AC），完整文件在 [unified/Solution.java](unified/Solution.java)，说明见 [unified/notes.md](unified/notes.md)。

```java
public ListNode reverseList(ListNode head) {
    ListNode prev = null;
    ListNode cur = head;
    while (cur != null) {
        ListNode next = cur.next; // 备份原来的下一个节点
        cur.next = prev;          // 当前节点指回已反转的部分
        prev = cur;               // prev 前进
        cur = next;               // cur 前进
    }
    return prev;
}
```

空链表时循环不进入，直接返回 `null`；单节点也会自然变成 `prev = head`。不需要单独写 `head.next == null`。

## 复杂度

时间 `O(n)`，额外空间 `O(1)`（只用了几个节点引用，递归版才有栈空间开销）。
