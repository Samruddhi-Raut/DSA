class Solution {
    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;
        for(int num : nums){
            low = Math.max(low, num);
            high += num;
        }

        while(low <= high){
            int mid = low + (high - low)/2;
            if(isPossible(nums, k , mid)){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return low;
    }

    public boolean isPossible(int[] nums, int k, long maxSum){
        int subarray = 1;
        long currSum = 0;
        for(int num : nums){
            if(currSum + num <= maxSum){
                currSum += num;
            }else{
                subarray++;
                currSum = num;
            }
        }
        return subarray <= k;
    }
}