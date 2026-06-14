//import java.util.*;
//class Solution{
//    int n;
//    int w[];
//    int v[];
//    int W;
//    int bestv=0;
//    int comknap(int n,int w[],int v[],int W){
//        this.n=n;
//        this.w=w;
//        this.v=v;
//        this.W=W;
//        dfs(0,0,0);
//        return bestv;
//    }
//    void dfs(int cw, int cv, int i) {
//        if (i >= n) {
//            System.out.printf("一个解,cw=%d,cv=%d\n", cw, cv);
//            if (cw <= W && cv > bestv)
//                bestv = cv;
//        } else {
//            System.out.printf("不选择物品i,dfs(%d,%d%d)\n", i, cw, cv, i + 1);
//            dfs(cw, cv, i + 1);
//        }
//        if (i < n && cw + w[i] <= W) {
//            System.out.printf("选择物品i,再选i一件,dfs(%d,%d,%d)\n", i, cw + w[i], cv + v[i], i);
//            dfs(cw + w[i], cv + v[i], i);
//        } else if (i < n) {
//            System.out.printf("选择物品i,不能再选i一件,dfs(%d,%d,%d)\n", i, cw + w[i], cv + v[i], i);
//        }
//        if (i < n && cw + w[i] <= W) {
//            System.out.printf("选择物品i,再选i一件,dfs(%d,%d,%d)\n", i, cw + w[i], cv + v[i], i + 1);
//            dfs(cw + w[i], cv + v[i], i + 1);
//        } else if (i < n) {
//            System.out.printf("选择物品i,不能再选i一件,dfs(%d,%d,%d)->cut\n", i, cw + w[i], cv + v[i], i + 1);
//        }
//    }
//}
//public class knap1{
//    public static void main(String[]  args){
//        Solution obj=new Solution();
//        int n=2;
//        int w[]={1,2};
//        int v[]={2,5};
//        int W=2;
//        System.out.printf("最大价值=%d\n",obj.comknap(n,w,v,W));
//        System.out.println();
//    }
//
//}
