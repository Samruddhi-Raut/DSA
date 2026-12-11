class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        int pSum = 0;
        int nSum = 0;

        for(int i=0; i<nums.length; i++){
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
        return Math.max(maxSum, Math.abs(minSum));

    }
}