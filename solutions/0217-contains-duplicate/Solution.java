/**
 * 217. 存在重复元素
 * https://leetcode.cn/problems/contains-duplicate/
 * 2026-12-24 · AC
 */
import java.util.HashSet;

public class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> P = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (P.contains(nums[i]))
                return true;
            P.add(nums[i]);
        }
        return false;
    }
}
