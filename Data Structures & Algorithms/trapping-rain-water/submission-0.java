class Solution {
    public int trap(int[] heights) {
        int n = heights.length;
        int lmax[] = new int[n];
        int rmax[] = new int[n];
        lmax[0] = heights[0];
        rmax[n-1]=heights[n-1];
        for(int i=1; i<n; i++) {
            lmax[i]= Math.max(lmax[i-1], heights[i]);
        }
        for(int i=n-2; i>=0; i--) {
            rmax[i]= Math.max(rmax[i+1], heights[i]);
        }
        int ans=0;
        for(int i=1; i<n-1; i++) {
            int area = Math.min(lmax[i], rmax[i])-heights[i];
            ans+=area;

        }
       
        return ans;
    }
}
