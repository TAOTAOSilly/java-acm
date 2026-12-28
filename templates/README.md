# Java ACM 模板速查

## 选哪种读入

| 场景 | 推荐 |
|---|---|
| 常规整数 / 单词，输入不是特别大 | `Scanner`，写法短 |
| 输入量很大（几十万个数、超长行） | `BufferedReader` + `StringTokenizer` 快读（见 `Main.java`） |
| 一整行带空格的内容（如 125） | `Scanner.nextLine()`，或直接用 `BufferedReader.readLine()` |

`Scanner` 小模板：

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println(n);
    }
}
```

- `sc.next()` 读一个词（遇到空格/换行停）；`sc.nextLine()` 读一整行。
- `nextInt()` 后面立刻 `nextLine()` 常读到残留空行；先单独 `sc.nextLine()` 吃掉换行，或改用 `next()`。
- OJ 里不要打印“请输入”等提示语，`main` 只向 `System.out` 写答案。
- 快读类 `FastScanner` 每次 `nextInt()` 都调用 `next()`；输入保证合法，最后读到 `null` 通常说明输入读完了。

## 常用集合

```java
// ArrayList：动态数组
ArrayList<Integer> list = new ArrayList<>();
list.add(3);
list.add(1);
int first = list.get(0);
list.set(0, 9);
list.remove(list.size() - 1); // 按下标删除
list.size();
list.contains(1);
for (int x : list) {
    System.out.println(x);
}

// HashSet：只记有没有出现过、自动去重
HashSet<Integer> seen = new HashSet<>();
boolean added = seen.add(5); // 第一次加入 true，重复加入 false
seen.contains(5);
seen.remove(5);
seen.size();

// HashMap：key → value
HashMap<Character, Integer> count = new HashMap<>();
char c = 'a';
count.put(c, count.getOrDefault(c, 0) + 1); // 计数＋1
count.get(c) - 1;                          // 取值
count.put(c, count.get(c) - 1);            // 计数－1
count.containsKey(c);                      // 判断 key 是否存在
for (int value : count.values()) {         // 只遍历所有值
    System.out.println(value);
}
```

## StringBuilder：大量拼接

```java
StringBuilder sb = new StringBuilder();
sb.append('4');
sb.append("56");
sb.reverse();
String ans = sb.toString();
```

`StringBuilder` 是可变字符序列：`append` 在末尾添加，`reverse()` 原地反转，`toString()` 转成 `String`。它省去 `char[]` 的容量和有效长度管理，小数据上未必更快。

## 提交前自查

- 文件名 `Main.java`，类名 `public class Main`，`main` 是 `public static void main(String[] args)`；
- 没有多余的 `import` 冲突或提示输出；
- `int` 不够时用 `long`，大数、计数不要溢出；
- 下标从 `0` 到 `length - 1`，`String` 用 `length()`，数组用 `length`；
- 边界：最小输入、空串、重复、只有一个元素、两数长度不同、最后还有进位。
