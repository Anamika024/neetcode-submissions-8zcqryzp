class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length<=1) {
            return nums.length;
        }
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums) {
            set.add(num);
        }
        int arr[]=new int[set.size()];
        int idx=0;
        for(int num : set) {
            arr[idx++]=num;
        }
        Arrays.sort(arr);
        int count=0, prev=arr[0], max=0;
        for(int i=1; i<arr.length; i++) {
            if(arr[i]==prev+1) {
                prev=arr[i];
                count++;
            }else {
                prev=arr[i];
                count=0;
            }
            max=Math.max(max, count);
            
        }
        return max+1;

    }
}
