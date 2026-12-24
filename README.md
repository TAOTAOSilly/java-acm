# java-acm

复试上机练习记录（Java），从 2026-12-24 起。

一题一个文件夹：存 LeetCode 提交版、思路和踩过的坑。慢慢攒，留个纪念。

## 打卡

| 日期 | 题号 | 题目 | 难度 | 状态 | 一句话思路 |
|---|---|---|---|---|---|
| 2026-12-24 | 704 | [二分查找](https://leetcode.cn/problems/binary-search/) | 简单 | AC（47/47） | 闭区间 `[low, high]`；`while (low < high)` + 结束后检查 `nums[low]`；坑：单元素、区间不缩小 |

## 目录

```text
java-acm/
  README.md
  .gitignore
  src/Main.java                 # 本地草稿 / 测试壳（当前是 704）
  test1.txt                     # 本地用的输入样例
  solutions/
    0704-binary-search/
      Solution.java             # LeetCode 提交版
      notes.md                  # 思路 + 踩坑 + 复杂度
```

## 约定

- `solutions/题号-短名/Solution.java` 放力扣提交的 `class Solution` 版本。
- `solutions/题号-短名/notes.md` 写 3–5 行：思路、复杂度、踩过的坑。
- `src/Main.java` 和 `test1.txt` 是当前做题的本地草稿，每题可以接着覆盖。
- 每做完一题，在 `README.md` 的打卡表加一行，再 `git commit`。

## 怎么加一题

1. 在 `solutions/` 下新建 `题号-短名` 文件夹。
2. 把力扣上 AC 的代码存成 `Solution.java`。
3. 写一份 `notes.md`。
4. 在 README 的打卡表加一行，commit。
