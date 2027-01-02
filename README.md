# java-acm

复试上机练习记录（Java），从 2026-12-24 起。

一题一个文件夹：存 LeetCode 提交版、思路和踩过的坑。慢慢攒，留个纪念。

## 打卡

| 日期 | 题号 | 题目 | 难度 | 状态 | 一句话思路 |
|---|---|---|---|---|---|
| 2026-12-24 | 704 | [二分查找](https://leetcode.cn/problems/binary-search/) | 简单 | AC（47/47） | 闭区间 `[low, high]`；`while (low < high)` + 结束后检查 `nums[low]`；坑：单元素、区间不缩小 |
| 2026-12-24 | 217 | [存在重复元素](https://leetcode.cn/problems/contains-duplicate/) | 简单 | AC | `HashSet` 记录见过的数；`contains` 命中就 true，否则 `add`，最后 false |
| 2026-12-25 | 20 | [有效的括号](https://leetcode.cn/problems/valid-parentheses/) | 简单 | AC | `char[]` 手写栈，`p` 指向栈顶；左括号先 `p++` 再入栈，右括号先判空再匹配，最后看 `p == -1` |
| 2026-12-25 | 242 | [有效的字母异位词](https://leetcode.cn/problems/valid-anagram/) | 简单 | AC（56/56） | `HashMap` 给 `s` 的字符计数、遍历 `t` 减一，最后 `values()` 全为 0；坑：`HashSet` 只记有无，不能处理次数 |
| 2026-12-26 | 125 | [验证回文串](https://leetcode.cn/problems/valid-palindrome/) | 简单 | AC（两版） | 原版用 `char[]` 筛选并转小写，首尾比较（`O(n)` 时间、`O(n)` 空间）；双指针进阶版也 AC，跳过非字母数字再比较，额外空间 `O(1)` |
| 2026-12-26 | 415 | [字符串相加](https://leetcode.cn/problems/add-strings/) | 简单 | AC（主解 + builder 版） | 主解用 `char[]` 从个位往高位存，`carry` 进位，反转并只返回前 `p` 位；复习时另写的 `StringBuilder` 变体也 AC |
| 2026-12-28 | 1 | [两数之和](https://leetcode.cn/problems/two-sum/) | 简单 | AC | `HashMap<Integer,Integer>` 记“数 → 下标”，对每个 `nums[i]` 先查 `target - nums[i]` 再存入；时间 `O(n)`、空间 `O(n)` |
| 2026-12-29 | 206 | [反转链表](https://leetcode.cn/problems/reverse-linked-list/) | 简单 | AC（两版） | 原版逐个反接；统一版用 `prev / cur / next` 四步循环，也 AC；坑：改 `next` 前先备份，判空顺序不能反 |
| 2026-12-30 | 83 | [删除排序链表中的重复元素](https://leetcode.cn/problems/remove-duplicates-from-sorted-list/) | 简单 | AC | 主解用哨兵 + `HashSet` 去重；利用有序性可只比较相邻节点，`O(1)` 额外空间版已收在 `optimized/`（本地验证） |
| 2026-12-31 | 141 | [环形链表](https://leetcode.cn/problems/linked-list-cycle/) | 简单 | AC（两版） | 原版用 `HashSet<ListNode>` 记录走过的节点引用；快慢指针版也 AC，`slow` 一步、`fast` 两步，有环必相遇，额外空间 `O(1)` |
| 2027-01-01 | 876 | [链表的中间结点](https://leetcode.cn/problems/middle-of-the-linked-list/) | 简单 | AC | 快慢指针：`slow` 走 1 步、`fast` 走 2 步；偶数长度返回第二个中间结点；时间 `O(n)`、额外空间 `O(1)` |
| 2027-01-01 | 234 | [回文链表](https://leetcode.cn/problems/palindrome-linked-list/) | 简单 | AC（两版） | 主解：快慢指针找中点 → 反转右半 → 左右比较；另一版边找中点边反转左半，少一趟；均 `O(n)` 时间、`O(1)` 额外空间 |
| 2027-01-02 | 144 | [二叉树的前序遍历](https://leetcode.cn/problems/binary-tree-preorder-traversal/) | 简单 | AC（递归版） | 辅助函数共享一个 `List`，按“根 → 左 → 右”收集；坑：把 `add` 放到左递归后变成了中序遍历 |

## 尝试记录（留作复盘）

| 日期 | 题号 | 尝试 | 结果 / 说明 |
|---|---|---|---|
| 2026-12-25 | 242 | [HashSet 版](solutions/0242-valid-anagram/attempts/01-hashset/Main.java) | 未 AC（力扣 56 个测试通过 50 个）：`HashSet` 只记字符有没有出现，没记出现几次；`aab` / `abb` 会误判成 `true` |
| 2026-12-25 | 242 | [HashMap 计数版（草稿）](solutions/0242-valid-anagram/attempts/02-hashmap/Main.java) | 已补上计数和 `map.values()` 检查；后来力扣提交通过（56/56），正式 AC 版见本题 `Solution.java` |
| 2026-12-30 | 21 | [首次草稿](solutions/0021-merge-two-sorted-lists/attempts/01-first-draft/Main.java) | 用户自述已发现问题，要求原样留档；待独立修正 |

## Java ACM 模板

- [templates/Main.java](templates/Main.java)：`BufferedReader` + `StringTokenizer` 快读骨架。
- [templates/README.md](templates/README.md)：什么时候用 `Scanner`、什么时候快读，以及 `ArrayList` / `HashMap` / `HashSet` / `StringBuilder` 的常用操作。

## 重点错题

- [重点错题本](重点错题.md)：21 合并两个有序链表，2026-12-30 加入，待用 `dummy + tail` 重做。

## 目录

```text
java-acm/
  README.md
  .gitignore
  solutions/
    0704-binary-search/
      Solution.java             # LeetCode 提交版
      notes.md                  # 思路 + 踩坑 + 复杂度
```

本地工作台（被 `.gitignore` 忽略，不推送）：`src/Main.java`、`test1.txt`。

## 约定

- `solutions/题号-短名/Solution.java` 放力扣提交的 `class Solution` 版本。
- `solutions/题号-短名/notes.md` 写 3–5 行：思路、复杂度、踩过的坑。
- `solutions/题号-短名/attempts/` 保存未 AC 的尝试，原样留档、不记入 AC 打卡。
- `src/Main.java` 和 `test1.txt` 是当前做题的本地草稿，每题可以接着覆盖；它们只在本机，不推 GitHub。
- 每做完一题，在 `README.md` 的打卡表加一行，再 `git commit`。

## 怎么加一题

1. 在 `solutions/` 下新建 `题号-短名` 文件夹。
2. 把力扣上 AC 的代码存成 `Solution.java`。
3. 写一份 `notes.md`。
4. 在 README 的打卡表加一行，commit。
