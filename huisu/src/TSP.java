import java.util.*;
class Solution{
    final int INF =0x3f3f3f3f;
    int A[][];
    int n;
    int s;
    int x[];
    int bestx[];
    int bestd=INF;
    void swap(int x[],int i,int j){
        int tmp=x[i];
        x[i]=x[j];
        x[j]=tmp;
    }
    void dfs(int d,int s,int i){
        if(i>=n){
            if(d+A[x[n-1]][s]<bestd){
                bestd=d+A[x[n-1]][s];
                bestx=Arrays.copyOf(x,n+1);
                bestx[n]=s;
            }
        }
        else{for(int j=i;j<n;j++){
            if(A[x[i-1]][x[j]]!=0&&A[x[i-1]][x[j]]!=INF){
                if(d+A[x[i-1]][x[j]]<bestd){
                    dfs(d+A[x[i-1]][x[j]],s,i+1);
                    swap(x,i,j);
                }
            }
        }
        }
    }
    void TSP1(int A[][],int n,int s){
        this.A=A;
        this.n=n;
        this.s=s;
        x=new int[n+1];
        x[0]=s;
        int k=1;
        for(int i=0;i<n;i++){
            if(i==s)continue;
            x[k++]=i;
        }
        int d=0;
        dfs(d,s,1);
        System.out.print("最短路径：");
        for(int j=0;j<bestx.length;j++){
            if(j==0)
                System.out.printf("%d",bestx[j]);
            else
                System.out.printf("->%d",bestx[j]);
        }
        System.out.printf("\n路径长度：%d\n",bestd);
    }
}
public class TSP{
    public static void main(String[] args){
        Solution obj=new Solution();
        int A[][]={{0,8,5,36},{6,0,8,6},{8,9,0,5},{7,7,8,0,}};
        int n=4;
        int s=1;
        obj.TSP1(A,n,s);
    }
}