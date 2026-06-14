import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Comparator;
class PNode{
    int i;
    int v;
    public PNode(int i,int v){
        this.i=i;
        this.v=v;
    }
}
 class exam2_9_2{
        public static int[] maxSlidingWindow(int[]nums,int k){
            int n=nums.length;
            PriorityQueue<PNode>maxpq=new PriorityQueue<>(
                    new Comparator<PNode>() {
                        @Override
                        public int compare(PNode o1, PNode o2) {
                            return o2.v- o1.v;
                        }
                    }
            );
            int[] ans=new int[n-k+1];
            int m=0;
            for(int i=0;i<n;i++){
                while(!maxpq.isEmpty()&&i-maxpq.peek().i>=k)
                    maxpq.poll();
                maxpq.offer(new PNode(i,nums[i]));
                if(i>=k-1)
                    ans[m++]=maxpq.peek().v;
            }
            return ans;
        }
        public static void main(String[] args){
            long start=System.currentTimeMillis();
            int[] nums={1,2,4,6,3,6,9,4};
            int k=3;
            System.out.println("nums:");
            for(int i=0;i<nums.length;i++)
                System.out.print(nums[i]+"");
            System.out.println();
            int[] ans=maxSlidingWindow(nums,k);
            System.out.println("求解");
            System.out.print("ans:");
            for(int x:ans)
                System.out.print(x+" ");
            System.out.println();
            long end=System.currentTimeMillis();
            long delta=end-start;
            System.out.println(delta+"ms");
        }
}