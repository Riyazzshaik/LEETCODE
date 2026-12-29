class Solution {
    public int largestAltitude(int[] gain) {
        int cur=0;
        int msum=0;
        int[] pre=new int[gain.length];
        pre[0]=gain[0];
        msum = Math.max(0, pre[0]); 

        for(int i=1;i<gain.length;i++){
            pre[i]=gain[i]+pre[i-1];
            
            msum=Math.max(msum,pre[i]);
        }
        return msum;    
    }
}