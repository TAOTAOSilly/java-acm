/**
 * 415. 字符串相加
 * https://leetcode.cn/problems/add-strings/
 * 2026-12-26 · AC（317/317）
 */
public class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int capacity = Math.max(i, j) + 2; // 较长串的长度 + 1，给最高位进位留位置
        char[] chars = new char[capacity];
        int p = 0; // 下一个写入位置；循环结束后也是有效位数
        int carry = 0;

        while (i >= 0 && j >= 0) {
            int d1 = num1.charAt(i) - '0';
            int d2 = num2.charAt(j) - '0';
            int sum = d1 + d2 + carry;
            chars[p++] = (char) ('0' + (sum % 10));
            carry = sum / 10;
            i--;
            j--;
        }

        while (i >= 0) {
            int d1 = num1.charAt(i) - '0';
            int sum = d1 + carry;
            chars[p++] = (char) ('0' + (sum % 10));
            carry = sum / 10;
            i--;
        }

        while (j >= 0) {
            int d2 = num2.charAt(j) - '0';
            int sum = d2 + carry;
            chars[p++] = (char) ('0' + (sum % 10));
            carry = sum / 10;
            j--;
        }

        if (carry > 0) {
            chars[p++] = (char) ('0' + carry);
        }

        int l = 0;
        int r = p - 1;
        while (l < r) {
            char temp = chars[l];
            chars[l] = chars[r];
            chars[r] = temp;
            l++;
            r--;
        }
        return new String(chars, 0, p);
    }
}
