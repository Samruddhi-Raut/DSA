class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0;
        int right = n-1;
        int k = n-1;

        while(left <= right){
            int leftS = nums[left] * nums[left];
            int rightS = nums[right] * nums[right];

            if(leftS > rightS){
                result[k] = leftS;
                left++;
            }else{
                result[k] = rightS;
                right--;
            }
            k--;
        } 
        return result;
    }
}