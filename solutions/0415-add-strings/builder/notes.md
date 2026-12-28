# 415 字符串相加 · StringBuilder 变体

- **日期**：2026-12-28
- **状态**：本地验证通过（8 个样例/边界 + 1000 组随机大数与 `BigInteger` 对拍）；尚未单独记入力扣 AC 打卡
- **主 AC 解**：`../Solution.java`（`char[]` 版）

## 思路

竖式加法不变，只把结果容器换成可变的 `StringBuilder sb`：

- 两个字符串都还有位时，从末位开始相加，余数 `sum % 10` 转成字符后用 `sb.append(...)` 拼进去；
- 调用 `appendRemaining` 处理 `num1`、`num2` 各自的剩余位，一路传递 `carry`；
- 所有位处理完，如果 `carry > 0` 再补最高位；
- 因为先从个位拼起，最后 `sb.reverse()`，再 `return sb.toString()`。

`appendRemaining(String num, int i, int carry, StringBuilder sb)` 是从原来的 `getCup` 改名来的：把较长字符串剩余位逐位加完并返回新的进位。

## 踩过的坑

- **两边都要处理剩余位**：最初只调用了 `getCup(num1, ...)`，漏了 `num2` 那次调用，`123 + 9` 对但 `9 + 123` 变成 `"12"`。两个方向的长度都要测。
- 一开始写成了 `StringBuffer`：它和 `StringBuilder` 方法几乎一样，但带同步锁，单线程机试应直接用 `StringBuilder`。
- 剩余位都处理完后仍可能留下 `carry = 1`，所以最后还要 `if (carry > 0) sb.append(...)`。
- `reverse()` 必须等所有位（包括最后进位）都 `append` 完再调用；不要每次 `insert(0, ...)`。

## 复杂度与体感

时间 `O(n)`（`n` 为较长串长度），额外空间 `O(n)`。`StringBuilder` 省掉了固定数组容量、有效长度 `p`、`'\0'` 和手写反转，代码更短；但小数据上可能比 `char[]` 直接写入略慢（对象和 `append` 开销），差别不影响正确性。
