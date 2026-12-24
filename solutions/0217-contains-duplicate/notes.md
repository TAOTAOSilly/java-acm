# 217 存在重复元素

- **链接**：https://leetcode.cn/problems/contains-duplicate/
- **日期**：2026-12-24
- **结果**：AC

## 思路

用 `HashSet` 记录已经见过的数字。遍历数组：如果 `contains` 命中就 `return true`；否则 `add` 进去。全部走完没有重复就 `return false`。

## 踩过的坑

- `HashSet<Integer> P;` 只是声明，还没创建对象；要写 `new HashSet<>()`。
- 循环结束后要 `return false;`，Java 要求所有路径都有返回值。

## 复杂度

时间 `O(n)`，空间 `O(n)`。
