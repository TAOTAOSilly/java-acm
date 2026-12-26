/**
 * 125. 验证回文串
 * https://leetcode.cn/problems/valid-palindrome/
 * 2026-12-26 · AC
 */
public class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        char[] trimmed = new char[n];
        int p = 0; // 下一个有效字符的写入位置；循环结束后也是有效字符个数

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                continue;
            }
            trimmed[p] = Character.toLowerCase(c);
            p++;
        }

        if (p == 0) {
            return true;
        }

        int mid = p / 2;
        for (int i = 0; i <= mid; i++) {
            char head = trimmed[i];
            char tail = trimmed[p - 1 - i];
            if (head != tail) {
                return false;
            }
        }
        return true;
    }
}
