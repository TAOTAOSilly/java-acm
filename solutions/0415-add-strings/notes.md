# 415 字符串相加

- **链接**：https://leetcode.cn/problems/add-strings/
- **日期**：2026-12-26
- **结果**：AC（317/317；力扣提交 1 ms，43.23 MB）

## 思路

用 `char[] chars` 从个位开始，把结果的低位到高位依次存起来。`i`、`j` 分别是 `num1`、`num2` 的末位下标，`carry` 是进位，`p` 是数组的下一个写入位置。

1. 两个字符串都还有位：取两端的数字，算 `d1 + d2 + carry`，余数 `sum % 10` 是当前位，`sum / 10` 是新的进位。
2. 较长的字符串还有剩余位：继续加剩余数字和 `carry`。
3. 所有位都加完：如果 `carry > 0`，再补上最高位。
4. 只反转已经写进去的有效部分 `[0, p - 1]`，最后 `return new String(chars, 0, p)`。

字符转换靠 `'0'` 的连续编码：字符转数字用 `Character - '0'`，数字转字符用 `(char) ('0' + digit)`。`char` 参与加减时会先提升成 `int`，所以转回 `char` 要强转。

## 踩过的坑

- **容量要按原长度算**：`i`、`j` 已经是末位下标，`Math.max(i, j) + 1` 只等于较长串的原长度，没有给最后进位留格子；应写成 `Math.max(i, j) + 2`，即 `Math.max(num1.length(), num2.length()) + 1`。例如 `99 + 99 = 198` 需要 3 位。
- **不能反转整个 `chars`**：没写到的格子默认是 `'\0'`。应只反转有效部分，`r = p - 1`，否则 `'\0'` 会被换到结果前面。
- **不能 `return chars.toString()`**：数组的 `toString()` 返回类似 `[C@...` 的对象地址串。要用 `new String(chars, 0, p)`，只取前 `p` 个有效字符，不带未用的 `'\0'`。
- 处理较长字符串剩余位的两个 while 里，也要把取出的数字加进 `carry` 重新计算当前和，不能沿用上一轮的 `sum`。
- 所有位处理完，最后的 `carry` 如果非 0 要补写一位。

## 复杂度

设 `n = max(num1.length(), num2.length())`：时间 `O(n)`，额外空间 `O(n)`（`char[]` 和返回的字符串）。

## StringBuilder 变体

复习时又用 `StringBuilder` 重写了一份，放在 [builder/Solution.java](builder/Solution.java)，说明见 [builder/notes.md](builder/notes.md)。它省去了固定数组容量和手动反转，但同样要处理两边的剩余位和最后的进位；本地验证通过，之后这份 builder 版也在力扣提交通过（AC）。
