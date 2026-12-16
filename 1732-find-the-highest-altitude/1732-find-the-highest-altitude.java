class Solution {
    public int largestAltitude(int[] gain) {
        int cur=0;
        int msum=0;
        for(int i=0;i<gain.length;i++){
            cur+=gain[i];
            msum=Math.max(msum,cur);
        }
        return msum;    
    }
}