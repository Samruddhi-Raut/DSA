class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        int pSum = 0;
        int nSum = 0;
        int totalSum = 0;

        for(int i=0; i< nums.length; i++){
            totalSum += nums[i];

            pSum += nums[i];
            maxSum = Math.max(maxSum, pSum);
            if(pSum < 0){
                pSum = 0;
            }

            nSum += nums[i];
            minSum = Math.min(minSum, nSum);
            if(nSum > 0){
                nSum = 0;
            }
        }
        if(maxSum < 0){
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }
}