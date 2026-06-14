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
    static int maxSubSum3(int[] a) {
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
    static int maxSubSum4(int[] a) {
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
   public static void main(String[] args) {
       int[] a={1,-2,3,10,-4,7,2,-5};
       int b[]={1,-2,3,132,-13,4,2,-1};
       System.out.print("a");
       for(int i=0;i<a.length;i++){
           System.out.printf(" %d ",a[i]);
       }
        System.out.printf("\n");
       System.out.printf("解法1：%d",maxSubSum1(a));
       System.out.printf("\n");
       System.out.printf("解法2：%d",maxSubSum2(a));
       System.out.printf("\n");
       System.out.printf("解法3：%d",maxSubSum3(a));
       System.out.printf("\n");
       System.out.printf("解法4：%d",maxSubSum4(a));
       System.out.printf("\n");
       System.out.print("b");
       for(int i=0;i<b.length;i++){
           System.out.printf(" %d ",b[i]);
       }
       System.out.println("\n");
       System.out.printf("解法1：%d",maxSubSum1(b));
       System.out.printf("\n");
       System.out.printf("解法2：%d",maxSubSum2(b));
       System.out.printf("\n");
       System.out.printf("解法3：%d",maxSubSum3(b));
       System.out.printf("\n");
       System.out.printf("解法4：%d",maxSubSum4(b));
   }
}


