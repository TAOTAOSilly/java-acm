# 144 二叉树的前序遍历

- **链接**：https://leetcode.cn/problems/binary-tree-preorder-traversal/
- **日期**：2027-01-02
- **结果**：AC（力扣提交通过，递归版）

## 思路

前序遍历是“根 → 左子树 → 右子树”。对外的方法只负责建结果列表，再用一个递归辅助函数收集节点：

```java
void preorder(TreeNode node, List<Integer> result) {
    if (node == null) return;
    result.add(node.val);
    preorder(node.left, result);
    preorder(node.right, result);
}
```

外部方法创建 `List<Integer> result = new ArrayList<>()`，调用 `preorder(root, result)` 后返回 `result`。

## 关键点

- 我在力扣第一次写成了 `preorder(node.left, result)` 再 `add(node.val)`，那样是**左 → 根 → 右**，属于中序遍历；前序必须先把根的值加进去，再递归左右。
- 把同一个 `List` 作为参数传给辅助函数，只在外部建一次列表并最终返回，比每次递归都新建并合并列表简单得多。
- 辅助函数返回 `void` 就够了；递归基是 `node == null`，直接返回。
- 本地草稿一开始还有 `import java.util.;` 少了 `*`，归档版已修正。

## 复杂度

时间 `O(n)`；递归调用栈深度 `O(h)`，结果列表 `O(n)`。
