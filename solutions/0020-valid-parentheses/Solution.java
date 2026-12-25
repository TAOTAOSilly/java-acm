/**
 * 20. 有效的括号
 * https://leetcode.cn/problems/valid-parentheses/
 * 2026-12-25 · AC
 */
public class Solution {
    public boolean isValid(String s) {
        int n = s.length();
        char[] stack = new char[n];
        stack[0] = s.charAt(0);
        int p = 0; // 栈顶下标

        if (stack[0] == ')' || stack[0] == '}' || stack[0] == ']') {
            return false;
        }
        for (int i = 1; i < n; i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                p++;
                stack[p] = c;
            } else {
                if (p == -1) {
                    return false;
                }
                if ((c == ')' && stack[p] == '(')
                        || (c == '}' && stack[p] == '{')
                        || (c == ']' && stack[p] == '[')) {
                    p--;
                } else {
                    return false;
                }
            }
        }
        return p == -1;
    }
}
