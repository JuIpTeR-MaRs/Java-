import java.util.*;

class Solution {
    final int INF = 0x3f3f3f3f;

    List<List<Integer>> Primes(int A[][], int n, int v) {
        List<List<Integer>> T = new ArrayList<>();
        int lowcost[] = new int[n];
        Arrays.fill(lowcost, INF);
        boolean inMST[] = new boolean[n];

        lowcost[v] = 0;

        for (int i = 0; i < n; i++) {

            int minCost = INF;
            int k = -1;
            for (int j = 0; j < n; j++) {
                if (!inMST[j] && lowcost[j] < minCost) {
                    minCost = lowcost[j];
                    k = j;
                }
            }

            if (k == -1) break;

            inMST[k] = true;


            if (lowcost[k] != 0) {
                List<Integer> edge = new ArrayList<>();

                for (int j = 0; j < n; j++) {
                    if (j != k && A[j][k] == lowcost[k]) {
                        edge.add(j);
                        break;
                    }
                }
                edge.add(k);
                edge.add(lowcost[k]);
                T.add(edge);
            }


            for (int j = 0; j < n; j++) {
                if (!inMST[j] && A[k][j] != 0 && A[k][j] < lowcost[j]) {
                    lowcost[j] = A[k][j];
                }
            }
        }

        return T;
    }
}

public class Main {
    static final int INF = 0x3f3f3f3f;

    public static void main(String[] args) {
        Solution obj = new Solution();
        int A[][] = {
                {0, 2, 4, 0, 0, 0},
                {2, 0, 1, 3, 2, 0},
                {4, 1, 0, 5, 3, 0},
                {0, 3, 5, 0, 2, 4},
                {0, 2, 3, 2, 0, 1},
                {0, 0, 0, 4, 1, 0}
        };
        int n = 6;
        int v = 0;
        List<List<Integer>> T = obj.Primes(A, n, v);
        System.out.println("一棵最小生成树");
        for (List<Integer> x : T) {
            System.out.printf("[%d,%d]:%d\n", x.get(0), x.get(1), x.get(2));
        }
    }
}