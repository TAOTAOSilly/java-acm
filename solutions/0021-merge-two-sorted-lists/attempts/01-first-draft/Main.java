//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
import java.util.*;
public class Main {
    public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            if (list1 == null ) {
                if (list2 != null) {
                    return list2;
                }
                return list1;
            }
            else {
                if (list2 == null) {
                    return list1;
                }
            } // 解决空串问题

            ListNode h = null; //生成预备返回的头节点
            ListNode p1 = list1;
            ListNode p2 = list2;
            while (p1 != null && p2 != null) {
                if ( p1.val <= p2.val) {
                    if (h == null) {
                        h = list1;
                    } //设置头节点
                    int val1 = p1.val;
                    ListNode final2 = p2;
                    while ( final2.next != null && final2.next.val <= val1) {
                        final2 = final2.next;
                    }
                    ListNode next1 = p1.next;
                    if ( next1 == null){
                        p1.next = p2;
                        return h;
                    }
                   ListNode fl_next = final2.next;
                    p1.next = p2;
                    final2.next = next1;
                    p1 = next1;
                    p2 = fl_next;
                }
                else  {
                    if (h == null) {
                        h = list2;
                    }
                    int val2 = p2.val;
                    ListNode final1 = p1;
                    while ( final1.next != null && final1.next.val <= val2) {
                        final1 = final1.next;
                    }
                    ListNode next2 = p2.next;
                    if ( next2 == null){
                        p2.next = p1;
                        return h;
                    }
                    ListNode fl_next = final1.next;
                    p2.next = p1;
                    final1.next = next2;
                    p1 = fl_next;
                    p2 = next2;
                }
            }
        return h;
    }


    public static void main(String[] args) {

    }
}
