import java.util.*;

class Solution {
    // 深度复制二维列表
    List<List<Integer>> deepcopy(List<List<Integer>> A) {
        List<List<Integer>> B = new ArrayList<>();
        for (List<Integer> x : A) {
            B.add(new ArrayList<>(x));
        }
        return B;
    }

    // 生成包含n个元素的所有子集
    public List<List<Integer>> subsets(int n) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); // 空集

        for (int i = 1; i <= n; i++) {
            List<List<Integer>> newSubsets = new ArrayList<>();
            for (List<Integer> subset : result) {
                // 添加当前元素i到现有子集中
                List<Integer> newSubset = new ArrayList<>(subset);
                newSubset.add(i);
                newSubsets.add(newSubset);
            }
            // 将原始子集和新生成的子集合并
            result.addAll(newSubsets);
        }

        return result;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        List<List<Integer>> ans = obj.subsets(10);
        System.out.println("Subsets:");
        for (List<Integer> x : ans) {
            System.out.println("[" + x.toString() + "]");
        }
    }
}