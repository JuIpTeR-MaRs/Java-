    import java.lang.reflect.Array;
    import java.util.*;
    class Qnode{
        public int i;
        public int vno;
        public int length;
        public Qnode(){}
        public Qnode(int i,int v,int l){
            this.i=i;
            vno=v;
            length=l;
        }
    }
    class Solution{
        final int MAXN=100;
        final int INF=0x3f3f3f3f;
        int n;
        int A[][][];
        int dist[]=new int [MAXN];
        int prev[]=new int [MAXN];
        int sum=0;
        void bfs(int s){
            Arrays.fill(dist,INF);
            dist[s]=0;
            PriorityQueue<Qnode> pqu=new PriorityQueue<Qnode>(new Comparator<Qnode>(){
                @Override
                public int compare(Qnode e1,Qnode e2){
                    return e1.length-e2.length;
                }
            });
            pqu.offer(new Qnode(0,s,0));
            while(!pqu.isEmpty()){
                Qnode e=pqu.poll();
                int u=e.vno;
                sum++;
                System.out.printf("(%d)出队%d,dist[%d]=%d\n",sum,u,u,dist[u]);
                for(int[] edj:A[u]){
                    int v=edj[0];
                    int w=edj[1];
                    System.out.printf("考虑相邻点%d",v);
                    if(dist[u]+w<dist[v]){
                        dist[v]=dist[u]+w;
                        Qnode e1=new Qnode();
                        e1.i=e.i+1;
                        e1.vno=v;
                        e1.length=dist[v];
                        System.out.printf("[%d,%d]:%d 修改dist[%d]=%d",u,v,w,v,dist[v]);
                        prev[v]=u;
                        System.out.printf("扩展%d,dist=%d\n",v,dist[v]);
                        pqu.offer(e1);
                        System.out.println("进队");
                    }else
                        System.out.printf("没有修改");
                }
            }
        }
        void dispapath(int s,int i){
            ArrayList<Integer>path=new ArrayList<>();
            if(s==i)return;
            if(dist[i]==INF)
                System.out.printf("源点%d到顶点%d没有路径\n",s,i);
            else {
                int k=prev[i];
                path.add(i);
                while(k!=s){
                    path.add(k);
                    k=prev[k];
                }
                path.add(s);
                System.out.printf("源点%d到顶点%d的最短路径长度:%d",s,i,dist[i]);
                for(int j=path.size()-1;j>=0;j--)
                    System.out.printf("%d",path.get(j));
                System.out.println();
            }
        }
        void slove(int A[][][],int n,int s){
            this.A=A;
            this.n=n;
            bfs(s);
            for(int i=0;i<n;i++){
                dispapath(s,n-1);
            }
            System.out.println("sum="+sum);
        }
    }
    public class shortestpath1 {
        public static void main(String[] args) {
            Solution obj=new Solution();
            int A[][][]={{{1,1},{2,2}},{{0,1},{2,3},{3,4}},{{0,2},{1,3},{3,5}},{{0,4},{1,5}}};
            int n=4;
            int s=0;
            obj.slove(A,n,s);
        }
    }