//import java.util.*;
//
//class Solution {
//    final int MAXN = 10;
//    final int INF = 0x3f3f3f3f;
//    int x[];
//    int bestx[];
//    int bestc = INF;
//    boolean used[];
//    int sum = 0;
//    int c[][];
//    int n;
//
//    int bound(int cost, int i) {
//        int minsum = 0;
//        for (int i1 = i; i1 < n; i1++) {
//            int minc = INF;
//            for (int j1 = 0; j1 < n; j1++) {
//                if (!used[j1] && c[i1][j1] < minc)
//                    minc = c[i1][j1];
//            }
//            minsum += minc;
//        }
//        return cost + minsum;
//    }
//
//    void dfs(int cost, int i) {
//        sum++;
//        if (i >= n) {
//            if (cost < bestc) {
//                bestc = cost;
//                bestx = Arrays.copyOf(x, n);
//            }
//        } else {
//            for (int j = 0; j < n; j++) {
//                if (!used[j]) {
//                    used[j] = true;
//                    x[i] = j;
//                    cost += c[i][j];
//                    if (bound(cost, i + 1) < bestc)
//                        dfs(cost, i + 1);
//                    used[j] = false;
//                    x[i] = 0;
//                    cost -= c[i][j];
//                }
//            }
//        }
//    }
//
//    void allocate(int c1[][], int n1) {
//        c = c1;
//        n = n1;
//        x = new int[n];
//        Arrays.fill(x, 0);
//        used = new boolean[n];
//        Arrays.fill(used, false);
//        dfs(0, 0);
//        System.out.println("最佳分配方案");
//        for (int k = 0; k < n; k++) {
//            System.out.printf("员工%d分配给任务%d\n", k, bestx[k]);
//        }
//        System.out.printf("总花费=%d\n", bestc);
//        System.out.printf("sum=%d\n", sum);
//    }
//}
//
//public class allocate2 {
//    public static void main(String[] args) {
//        Solution obj = new Solution();
//        int n = 5; // 修改为 5 以匹配 c 数组的大小
//        int c[][] = { { 0, 3, 2, 4, 5 }, { 3, 0, 1, 2, 3 }, { 2, 1, 0, 1, 2 }, { 4, 2, 1, 0, 1 }, { 5, 3, 2, 1, 0 } };
//
//        obj.allocate(c, n);
//    }
//}