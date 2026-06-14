import java.util.ArrayList;
import java.util.List;

public class Permutations {

    // 递归方法，用于生成全排列
    private static void permute(List<Integer> nums, List<List<Integer>> result, int start) {
        // 当起始索引达到数组末尾时，表示一个排列已完成
        if (start == nums.size()) {
            result.add(new ArrayList<>(nums)); // 添加当前排列到结果集中
        } else {
            for (int i = start; i < nums.size(); i++) {
                // 交换当前索引与起始索引的元素
                Collections.swap(nums, start, i);
                // 对剩余元素进行递归排列
                permute(nums, result, start + 1);
                // 递归返回后，再将元素交换回来，以恢复原始数组状态
                Collections.swap(nums, start, i); // 这步是回溯的关键
            }
        }
    }

    // 主方法，用于生成从1到n的全排列
    public static List<List<Integer>> generatePermutations(int n) {
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            nums.add(i);
        }
        List<List<Integer>> result = new ArrayList<>();
        permute(nums, result, 0); // 从索引0开始递归排列
        return result;
    }

    public static void main(String[] args) {
        int n = 5; // 可以根据需要修改n的值
        List<List<Integer>> permutations = generatePermutations(n);
        System.out.println("全排列如下：");
        for (List<Integer> permutation : permutations) {
            System.out.println(permutation);
        }
    }
}