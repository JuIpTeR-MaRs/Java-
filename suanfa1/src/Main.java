class maxsubs{
    static int maxSubSum1(int[] a) {
        int n=a.length;
        int maxsum=0,cursum;
       for(int i=0;i<n;i++){
           for(int j=i;j<n;j++){
               cursum=0;
               for(int k=i;k<=j;k++){
                   cursum+=a[k];
               }
               maxsum=Math.max(maxsum,cursum);
           }
       }
        return maxsum;
    }
    static int maxSubSum2(int[] a) {
        int n=a.length;
        int Sum[]=new int[n+1];
        Sum[0]=0;
        for(int i=1;i<=n;i++){
            Sum[i]=Sum[i-1]+a[i-1];
        }
        int maxsum=0,cursum;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                cursum=Sum[j+1]-Sum[i];
                maxsum=Math.max(maxsum,cursum);
            }
        }
        return maxsum;
    }
    int maxSubSum3(int[] a) {
        int n=a.length;
        int maxsum=0,cursum;
        for(int i=0;i<n;i++){
            cursum=0;
            for(int j=i;j<n;j++){
                cursum+=a[j];
                maxsum=Math.max(maxsum,cursum);
            }
        }
        return maxsum;
    }
    int maSubSum4(int[] a) {
        int n=a.length;
        int maxsum=0,cursum=0;
        for(int i=0;i<n;i++){
            cursum+=a[i];
            if(cursum>=maxsum)
                maxsum=cursum;
            else if(cursum<0)
                cursum=0;
        }
        return Math.max(maxsum,0);
    }
    public class Main {
        public  void main(String[] args) {
            int a[]=new int[]{1,-2,3,10,-4,7,2,-5};
            maxSubSum1(a);

        }
    }
}

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
