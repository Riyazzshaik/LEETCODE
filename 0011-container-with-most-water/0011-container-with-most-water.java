class Solution {
    public int maxArea(int[] height) {
        int max=0;
        int n=height.length;

        int l=0;
        int r=n-1;
        while(l<r){
            int h=Math.min(height[l],height[r]);
            int w=r-l;
            int a=h*w;
            max=Math.max(max,a);
            if(height[l]<height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return max;
    }
}