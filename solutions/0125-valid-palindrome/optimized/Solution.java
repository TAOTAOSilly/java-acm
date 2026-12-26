/**
 * 125. 验证回文串 · 进阶双指针版（O(1) 额外空间）
 * https://leetcode.cn/problems/valid-palindrome/
 * 2026-12-26 · AC（力扣提交通过）；原 AC 版见 ../Solution.java
 */
public class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            char l = s.charAt(left);
            char r = s.charAt(right);

            if (!Character.isLetterOrDigit(l)) {
                left++;
                continue;
            }
            if (!Character.isLetterOrDigit(r)) {
                right--;
                continue;
            }

            if (Character.toLowerCase(l) != Character.toLowerCase(r)) {
                return false;
            }

            left++;
            right--;
        }
        return true;
    }
}
