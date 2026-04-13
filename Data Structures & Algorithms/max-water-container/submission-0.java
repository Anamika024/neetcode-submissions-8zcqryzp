class Solution {
    public int maxArea(int[] heights) {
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
        int l=0, r=n-1, max=0;
        while(l<r) {
            int area = (r-l) * Math.min(lmax[l], rmax[r]);
            max=Math.max(max, area);
            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return max;
    }
}
