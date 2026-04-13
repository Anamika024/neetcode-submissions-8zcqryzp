//time comp=O(N), Space comp=O(N)
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            if(set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
 
    }
}

// //time comp=O(NlongN), Space comp=O(1)
// class Solution {
//     public boolean hasDuplicate(int[] nums) {
//         Arrays.sort(nums);
//         for(int i=1; i<nums.length; i++) {
//             if(nums[i-1]==nums[i]) {
//                 return true;
//             }
//         }
//         return false;
 
//     }
// }

// //time comp=O(N^2), Space comp=O(1)
// class Solution {
//     public boolean hasDuplicate(int[] nums) {
//         for(int i=0; i<nums.length; i++) {
//             for(int j=i+1; j<nums.length; j++) {
//                 if(nums[i]==nums[j]) {
//                     return true;
//                 }
//             }
//         }
//         return false;
 
//     }
// }


