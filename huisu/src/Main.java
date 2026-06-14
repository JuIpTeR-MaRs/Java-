//import java.util.*;
//class Goods{
//    public int no;
//    public int w;
//    public int v;
//    public Goods(int no,int w,int v){
//        this.no=no;
//        this.w=w;
//        this.v=v;
//    }
//}
//class Solution{
//    Goods g[];
//    int W;
//    int n;
//    int x[];
//    int bestx[];
//    int bestv=0;
//    int sum=0;
//    double bound(int cw,int cv,int i){
//        int rw=W-cw;
//        double b=cv;
//        int j=i;
//        while(j<n&&g[j].w<=rw){
//            rw-=g[j].w;
//            b+=g[j].v;
//            j++;
//        }
//        if(j<n) {
//            b += (double) g[j].v / g[j].w * rw;
//        }
//        return b;
//    }
//    void dfs(int cw,int cv,int i){
//        sum++;
//        if(i>=n){
//            System.out.printf("找到第一个解[%d,%d]\n",cw,cv);
//            if(cw<W&&cv>bestv){
//            bestv=cv;
//            bestx=Arrays.copyOf(x,n);
//    }
//}
//        else{
//        if(cw+g[i].w<=W){
//            x[i]=1;
//            dfs(cw+g[i].w,cv+g[i].v,i+1);
//        }
//        double b=bound(cw,cv,i+1);
//        if(b>bestv){
//            x[i]=0;
//            dfs(cw,cv,i+1);
//        }
//        }
//        }
//        void dispg(){
//        System.out.printf("   i\tno\tw\tv\tv/w\n");
//        for(int i=0;i<n;i++){
//            System.out.printf("%d\t%d\t%d\t%d/t%.2f\n",i,g[i].no,g[i].w,g[i].v,(double)g[i].v/g[i].w);
//        }
//
//        }
//    void knap(Goods g[],int w){
//        this.g=g;
//        this.W=w;
//        this.n=g.length;
//        System.out.println("求解过程");
//        System.out.print("排序前\n");
//        dispg();
//        Arrays.sort(g,new Comparator<Goods>(){
//            @Override
//            public int compare(Goods o1,Goods o2){
//                if((double)o2.v/o2.w>=(double)o1.v/o1.w)
//                    return 1;
//                else
//                    return -1;
//            }
//        });
//        System.out.print("排序后\n");
//        dispg();
//        x=new int[n];
//        Arrays.fill(x,0);
//        dfs(0,0,0);
//        System.out.printf("最佳装填方案");
//        for(int i=0;i<n;i++){
//            if(bestx[i]==1)
//                System.out.printf("选取%d个物品\n",g[i].no);
//
//        }
//        System.out.printf("总量量=%d,总价值=%d\n",W,bestv);
//        System.out.printf("sum="+sum);
//    }
//    }
//public class Main{
//    public static void main(String[] args){
//        Solution obj=new Solution();
//        Goods g[]={new Goods(0,5,4),new Goods(1,3,4),new Goods(2,2,3),new Goods(3,1,1)};
//        int W=6;
//        obj.knap(g,W);
//        System.out.println();
//    }
//}