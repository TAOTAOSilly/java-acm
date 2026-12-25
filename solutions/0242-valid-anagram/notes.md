# 242 有效的字母异位词

- **链接**：https://leetcode.cn/problems/valid-anagram/
- **日期**：2026-12-25
- **结果**：AC（56/56；力扣提交 15 ms，45.74 MB）

## 思路

先比较两个字符串的长度，不同就 `return false`。用 `HashMap<Character, Integer>` 统计 `s` 中每个字符出现的次数：遇到一个字符就加一。然后遍历 `t`：map 中没有这个字符就返回 `false`，否则把该字符的计数减一。最后遍历 `map.values()`，只要有一个计数不为 0 就返回 `false`，全部归零才返回 `true`。

## 踩过的坑

- 第一版只比较长度，再用 `HashSet.contains` 判断 `t` 的字符是否在 `s` 中出现过。`HashSet` 只记“有没有”，不记“出现几次”，所以 `aab` / `abb` 会被误判成 `true`，力扣 56 个测试只过了 50 个。
- 第二个循环一开始笔误又写了 `s.charAt(i)`，应该遍历 `t`。
- 计数减到 0 之后 key 仍在 map 里，`containsKey(c)` 仍然是 `true`；如果 `t` 中这个字符再多出现一次，计数会变成 `-1`。最后的 `values()` 检查会发现它不是 0。
- `map.get(c) + 1` 在 key 第一次出现时，`get` 返回 `null`，自动拆箱会抛 `NullPointerException`；用 `getOrDefault(c, 0)` 从 0 开始计数。

## 复杂度

时间 `O(n)`；空间 `O(k)`，`k` 为不同字符数（这题最多 26 个）。
