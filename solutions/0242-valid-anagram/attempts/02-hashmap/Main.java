//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
import java.util.*;
public class Main {
    public boolean isAnagram(String s, String t) {
        int n_s = s.length();
        int n_t = t.length();

        if (n_s != n_t)
            return false;
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i = 0; i < n_s; i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < n_t; i++) {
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

     public static void main(String[] args) {

    }
}
