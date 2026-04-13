class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int l=0, r=nums.length-1;
        // Arrays.sort(nums);
        // int ans[] = new int[2];
        // while(l<r) {
        //     if(nums[l]+nums[r]==target) {
        //         ans[0]=l;
        //         ans[1]=r;
        //     }else if(nums[l]+nums[r]>target) {
        //         r--;
        //     }else {
        //         l++;
        //     }
        //     l++;
        //     r--;
        // }

        for(int i=0; i<nums.length; i++) {
            for(int j=i+1; j<nums.length; j++) {
                if(nums[i]+nums[j]==target) {
                    return new int[] {i, j};
                }
            }
        }
        return  new int[] {-1, -1};
    }
}
