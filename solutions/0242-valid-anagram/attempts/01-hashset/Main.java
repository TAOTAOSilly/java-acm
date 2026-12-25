//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
import java.util.*;
public class Main {
    public boolean isAnagram(String s, String t) {
        int n_s = s.length();
        int n_t = t.length();
        boolean flag = true; //表示是否为符合要求的情况；
        if (n_s != n_t)
            return false;
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < n_s; i++) {
            set.add(s.charAt(i));
        }
        for (int i = 0; i < n_t; i++) {
            if (!set.contains(t.charAt(i))) {
                flag = false;
            }
            
        }
        return flag;
    }

     public static void main(String[] args) {

    }
}
