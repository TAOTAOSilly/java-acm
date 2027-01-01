# 234 回文链表 · 一趟写法

- **日期**：2027-01-01
- **结果**：AC（力扣提交通过）；两阶段主解见 `../Solution.java`

## 思路

在 876 找中点的循环里，`slow` 每离开一个节点，就顺手用 `prev` 把它反转进前半段：

```java
fast = fast.next.next;
ListNode next = slow.next; // 先备份
slow.next = prev;          // 反接
prev = slow;               // prev 是反转后左半的头
slow = next;               // slow 继续找中点
```

循环结束后：

- 偶数长度：`fast == null`，`slow` 是右半段第一个节点，`prev` 是反转后的左半，直接比较；
- 奇数长度：`fast != null` 且 `fast.next == null`，`slow` 在正中间，先 `slow = slow.next` 跳过中心，再和 `prev` 比较。

`prev` 走完仍未发现不同的值就是回文。

## 关键点

- 先保存 `slow.next` 再改 `slow.next = prev`，否则链表会断。
- 奇数用 `fast != null` 判断，跳过中间节点后才比较。
- 比较阶段 `prev` 和 `slow` 长度相同；`prev` 先走完时停下。
- 这版把“找中点”和“反转左半”合成一个循环，时间 `O(n)`、额外空间 `O(1)`，和两阶段版复杂度相同，只是少了一趟。
