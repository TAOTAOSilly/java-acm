# 125 验证回文串

- **链接**：https://leetcode.cn/problems/valid-palindrome/
- **日期**：2026-12-26
- **结果**：AC（力扣提交通过）

## 思路

先开一个和原字符串一样长的 `char[] trimmed`，用 `p` 记录下一个有效字符写在哪。遍历 `s`：`Character.isLetterOrDigit(c)` 为 `false` 的空格和标点直接跳过；有效的字符用 `Character.toLowerCase(c)` 转成小写，存进 `trimmed[p]`，然后 `p++`。

如果 `p == 0`，说明原字符串里全是空格或标点，直接返回 `true`。否则用 `i` 从头、`p - 1 - i` 从尾向中间比较，遇到不同就返回 `false`，全部相同返回 `true`。

## 关键点

- `Character.isLetterOrDigit(c)` 只负责判断，不会删字符；`Character.toLowerCase(c)` 返回转换后的新 `char`，要存下来或直接比较，原来的 `c` 不会变。
- `p` 既是下一个写入位置，也是筛选后的长度；最后一个有效字符的下标是 `p - 1`。
- `p == 0` 必须先返回，不然 `p - 1 - i` 会变成 `-1`，访问 `trimmed[-1]` 越界。
- 循环写 `i <= mid` 会多比较一次（偶数长度时中间一对重复比较，奇数长度时中间字符和自己比较），不影响正确性；写 `i < mid` 就可以省掉。

## 复杂度

时间 `O(n)`，空间 `O(n)`（多开了 `char[]`）。这已经是线性时间，并不是 `O(n²)` 的慢解法。力扣的进阶要求是 `O(1)` 额外空间：可以直接用左右两个下标在原字符串上走，跳过非字母数字再比较，不必新建数组。

## 进阶双指针版本

后来把进阶思路也写了出来，原样收录在 [optimized/Solution.java](optimized/Solution.java)，说明见 [optimized/notes.md](optimized/notes.md)。它不开新数组，左右指针跳过非字母数字并做小写比较，额外空间 `O(1)`；本地样例和边界通过，之后这份双指针版也在力扣提交通过（AC）。
