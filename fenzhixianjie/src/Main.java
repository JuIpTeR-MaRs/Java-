//import java.lang.reflect.Array;
//import java.util.*;
//
//class Qnode{
//    int i;
//    int x[];
//    boolean used[];
//    int cost;
//    int lb;
//}
//
//class Solution {
//    final int MAXN=10;
//    final int INF=0x3f3f3f3f;
//    int x[];
//    int bestx[];
//    int bestc=INF;
//    boolean used[];
//    int sum=0;
//    int c[][];
//    int n;
//
//
//    public Solution(int n) {
//        this.n = n;
//        this.x = new int[n];
//        this.bestx = new int[n];
//        this.used = new boolean[n];
//    }
//
//    void bound(Qnode e) {
//        int minsum = 0;
//        for (int i1 = e.i; i1 < n; i1++) {
//            int minc = INF;
//            for (int j1 = 0; j1 < n; j1++) {
//                if (e.used[j1] == false && c[i1][j1] < minc)
//                    minc = c[i1][j1];
//                minsum += minc;
//            }
//        }
//        e.lb = minsum + e.cost;
//    }
//
//    void disptmp(Qnode e){
//        System.out.printf("（i=%d,cost=%d,",e.i,e.cost);
//        System.out.printf("x=[");
//        for(int j=0;j<e.x.length-1;j++)
//            System.out.printf("%d,",e.x[j]);
//        System.out.printf("%d],used=[",e.x[e.x.length-1]);
//        for(int j=0;j<e.used.length-1;j++){
//            System.out.print(e.used[j]+",");
//        }
//        System.out.printf("%s],lb=%d\n", e.used[e.used.length-1], e.lb);
//    }
//
//    void EnQueue(Qnode e,PriorityQueue<Qnode> pqu){
//        if(e.i==n){
//            System.out.printf("一个解");disptmp(e);
//            if(e.cost<bestc){
//                bestc=e.cost;
//                bestx=Arrays.copyOf(e.x,n);
//                System.out.printf("最优解bestc=%d\n",bestc);
//            }
//        }
//        else pqu.offer(e);
//    }
//
//    void bfs(){
//        PriorityQueue<Qnode> pqu=new PriorityQueue<Qnode>(new Comparator<Qnode>(){
//            public int compare(Qnode e1,Qnode e2){
//                return e1.lb-e2.lb;
//            }
//        });
//        Qnode e=new Qnode();
//        e.i=0;
//        e.cost=0;
//        e.x=new int[n];
//        e.used=new boolean[n];
//        bound(e);
//        pqu.offer(e);
//        while(!pqu.isEmpty()){
//            e=pqu.poll();
//            System.out.printf("(%d)出队结点",++sum);disptmp(e);
//            for(int j=0;j<n;j++){
//                if(e.used[j]) continue;
//                Qnode e1=new Qnode();
//                e1.i=e.i+1;
//                e1.x= Arrays.copyOf(e.x,n);
//                e1.x[e.i]=j;
//                e1.used= Arrays.copyOf(e.used,n);
//                e1.used[j]=true;
//                e1.cost=e.cost+c[e.i][j];
//                bound(e1);
//                System.out.printf("选择任务j=%d结点",j);disptmp(e1);
//                if(e1.lb<bestc){
//                    System.out.printf("->进队\n");
//                    EnQueue(e1,pqu);
//                }else
//                    System.out.printf("->不进队\n");
//            }
//        }
//    }
//
//    void allocate(int c1[][],int n1){
//        c=c1;
//        n=n1;
//        bfs();
//        System.out.println("最优分配方案");
//        for(int k=0;k<n;k++){
//            System.out.printf("人员%d分配任务%d\n",k,bestx[k]);
//        }
//        System.out.printf("总花费为%d\n",bestc);
//        System.out.printf("sum=%d\n",sum);
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//        int n=4;
//
//        int c[][]={{9,2,7,8},{6,4,3,7},{5,8,1,8},{7,6,9,2}};
//        Solution obj=new Solution(n);
//        obj.allocate(c,n);
//    }
//}