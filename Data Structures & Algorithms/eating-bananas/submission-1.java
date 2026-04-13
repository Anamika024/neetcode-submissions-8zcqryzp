class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int p : piles) {
            max=Math.max(max, p);
        }
        int l=1, r=max, ans=r;
        while(l<=r) {
            int m= l+(r-l)/2;
            int time = helper(piles, m); 
            if(time<=h) {
                ans=m;
                r=m-1;
            }else {
                l=m+1;
            }
        }
        return ans;
    }
    public int helper(int[] arr, int k) {
        int time=0;
        for(int i=0; i<arr.length; i++) {
            time += arr[i]%k==0 ? arr[i]/k : (arr[i]/k)+1;//Basically calculating ceil value
        }
        return time;
    }
}
