/**
 * 704. 二分查找
 * https://leetcode.cn/problems/binary-search/
 * 2026-12-24 · AC（47/47）
 */
public class Solution {
    public int search(int[] nums, int target) {
        int low = 0, high;
        high = nums.length - 1;
        int mid = (low + high) / 2;
        while (low < high) {
            if (target == nums[mid]) {
                return mid;
            } else {
                if (target < nums[mid]) {
                    high = mid - 1;
                    mid = (low + high) / 2;
                } else {
                    low = mid + 1;
                    mid = (low + high) / 2;
                }
            }
        }
        if (target == nums[low]) {
            return low; // 检查 low == high 的情形
        }
        return -1;
    }
}
