/**
 * 242. 有效的字母异位词
 * https://leetcode.cn/problems/valid-anagram/
 * 2026-12-25 · AC（56/56）
 */
import java.util.HashMap;

public class Solution {
    public boolean isAnagram(String s, String t) {
        int nS = s.length();
        int nT = t.length();

        if (nS != nT) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < nS; i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < nT; i++) {
            char c = t.charAt(i);
            if (!map.containsKey(c)) {
                return false;
            }
            map.put(c, map.getOrDefault(c, 0) - 1);
        }

        for (int value : map.values()) {
            if (value != 0) {
                return false;
            }
        }
        return true;
    }
}
