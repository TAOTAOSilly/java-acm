/**
 * 415. 字符串相加 · StringBuilder 变体
 * https://leetcode.cn/problems/add-strings/
 * 2026-12-28 · AC（力扣提交通过）；主 AC 解见 ../Solution.java
 */
public class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        StringBuilder sb = new StringBuilder();

        while (i >= 0 && j >= 0) {
            int d1 = num1.charAt(i) - '0';
            int d2 = num2.charAt(j) - '0';
            int sum = d1 + d2 + carry;
            sb.append((char) ('0' + (sum % 10)));
            carry = sum / 10;
            i--;
            j--;
        }

        carry = appendRemaining(num1, i, carry, sb);
        carry = appendRemaining(num2, j, carry, sb);
        if (carry > 0) {
            sb.append((char) ('0' + carry));
        }

        sb.reverse();
        return sb.toString();
    }

    private int appendRemaining(String num, int i, int carry, StringBuilder sb) {
        while (i >= 0) {
            int digit = num.charAt(i) - '0';
            int sum = digit + carry;
            sb.append((char) ('0' + (sum % 10)));
            carry = sum / 10;
            i--;
        }
        return carry;
    }
}
