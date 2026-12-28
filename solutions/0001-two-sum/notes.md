# 1 两数之和

- **链接**：https://leetcode.cn/problems/two-sum/
- **日期**：2026-12-28
- **结果**：AC（力扣提交通过）

## 思路

先用两层循环暴力：固定 `i`，从 `i + 1` 往后找 `nums[i] + nums[j] == target`，时间 `O(n²)`。

优化成哈希表一遍扫描：`HashMap<Integer, Integer> seen` 的 key 是**数值**，value 是它**出现过的下标**。遍历到 `nums[i]` 时，先算需要的补数 `need = target - nums[i]`，查 `seen.containsKey(need)`：

- 存在：返回 `{seen.get(need), i}`；
- 不存在：把当前数存成 `seen.put(nums[i], i)`，继续。

时间 `O(n)`，额外空间 `O(n)`。

## 关键点

- 先查再存：当前数还没放进 `seen`，所以不会拿同一个下标用两次。`[3, 3]`、`target = 6` 时，第 2 个 `3` 能查到第 1 个 `3`，返回 `[0, 1]`。
- `HashMap.get(need)` 找不到 key 时返回 `null`，用 `containsKey` 判断更直接；不要用 `get(need) != 0`，因为下标 `0` 是有效答案。
- Java 要求所有路径都有返回值。循环结束后补 `return new int[] {};`（空数组）。题目保证恰有一组答案，这个分支实际不会执行，但编译器不知道。
- 力扣允许答案下标按任意顺序返回；这里统一返回从小到大的 `[seen.get(need), i]`。
