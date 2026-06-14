import java.util.*;
class Edge{
    int u;
    int v;
    int w;
    public Edge(int u,int v,int w){
        this.u=u;
        this.v=v;
        this.w=w;
    }
}
class Solutions{
    final int INF = 0x3f3f3f3f;
    int parent[];
    int rnk[];
    void Init(int n){
        for (int i = 0; i < n; i++){
            parent[i]=i;
            rnk[i]=0;
        }
    }
    int Find(int x){
        if (parent[x]==x)
            return x;
        return parent[x];
    }
    void Union(int rx,int ry){
        if (rnk[rx]>rnk[ry]) {
            parent[ry] = rx;
        } else{
            if (rnk[rx]==rnk[ry])
                rnk[rx]++;
            parent[ry] = rx;
        }
    }
    List<List<Integer>>Kruskal(int A[][],int n){
        parent=new int[n];
        rnk=new int[n];
        ArrayList<List<Integer>> T=new ArrayList<>();
        ArrayList<Edge> E=new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (A[i][j] != INF) {
                    E.add(new Edge(i, j, A[i][j]));
                }
            }
        }
        Collections.sort(E, new Comparator<Edge>() {
            @Override
            public int compare(Edge o1, Edge o2) {
                return o1.w - o2.w;
            }
        });
        Init(n);
        int k=0;
        int j=0;
        while (k<n-1){
            int u1=E.get(j).u;
            int v1=E.get(j).v;
            int sn1=Find(u1);
            int sn2=Find(v1);
            if (sn1!=sn2){
                ArrayList<Integer> edge=new ArrayList<>();
                edge.add(u1);
                edge.add(v1);
                edge.add(E.get(j).w);
                T.add(edge);
                Union(sn1,sn2);
                k++;
            }
            j++;
        }
        return T;
    }
}
public class Kruskal {
    static final int INF = 0x3f3f3f3f;

    public static void main(String[] args) {
        Solutions obj = new Solutions();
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
        List<List<Integer>> T = obj.Kruskal(A,n);
        System.out.println("一棵最小生成树");
        for (List<Integer> x : T) {
            System.out.printf("[%d,%d]:%d\n", x.get(0), x.get(1), x.get(2));
        }
    }
}