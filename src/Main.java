//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static int searchTarget(int[] nums,int target) {
        int low = 0,high;
        high = nums.length - 1;
        int mid = (low+high)/2;
        while ( low < high) {
            if (target == nums[mid]) {
                return mid;
            }
            else {
                if ( target < nums[mid] ) {
                    high = mid - 1;
                    mid = (low + high)/ 2;
                }
                else {
                    low = mid + 1 ;
                    mid = (low + high)/ 2;
                }
            }
        }
        if ( target == nums[low]) {
            return low; //检查一下low == high 的情形；
        }
        return -1;
    }
    public static void main(String[] args) {
        Main m = new Main();          // 造一个 Main 对象
        int[] nums = {-1, 0, 3, 5, 9, 12};

        System.out.println(m.searchTarget(nums, 9));   // 期望 4
        System.out.println(m.searchTarget(nums, 2));   // 期望 -1
        System.out.println(m.searchTarget(nums, -1));  // 期望 0
        System.out.println(m.searchTarget(nums, 13));  // 期望 -1
        System.out.println(m.searchTarget(new int[]{5}, 5)); // 期望 0
    }
}