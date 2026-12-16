class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0, zeros=0;
        int maxLength = 0;
        for(int high =0; high<nums.length; high++){
            if(nums[high] == 0){
                zeros++;
            }
            while(zeros > k){
                if(nums[low] == 0){
                    zeros--;
                }
                low++;
            }
            int length = high - low + 1;
            maxLength = Math.max(maxLength, length);
        }
        return maxLength;
    }
}