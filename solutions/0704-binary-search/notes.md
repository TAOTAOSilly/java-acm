# 704 二分查找

- **链接**：https://leetcode.cn/problems/binary-search/
- **日期**：2026-12-24
- **结果**：AC（47/47）

## 思路

有序数组，用闭区间 `[low, high]`：每次看 `mid`；`target` 小就去左半，`target` 大就去右半。

## 踩过的坑

- 一开始用 `while (low != high)` 判断，单元素 / 边界时会漏检查,导致high < low 但是陷入空转。
- 区间必须真的缩小：`high = mid - 1`，`low = mid + 1`。
- 循环结束 `low == high` 时，还要检查 `nums[low]` 是不是 `target`。

## 复杂度

时间 `O(log n)`，空间 `O(1)`。
